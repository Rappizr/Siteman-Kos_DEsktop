package id.ac.polinema.sitemankos.model;

import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Service Verifikasi Pembayaran dengan PostgreSQL dan PreparedStatement.
 */
public class VerifikasiPembayaranService {
    private final DateTimeFormatter formatterTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public List<PembayaranKos> cariPembayaran(StatusPembayaran statusFilter, LocalDate tanggalFilter) {
        List<PembayaranKos> hasil = new ArrayList<>();
        // untuk merangkai sql secara dinamis dr filter mana aja yg aktif
        StringBuilder sql = new StringBuilder(
                "SELECT id, nama_penghuni, kamar, jenis, nominal, tanggal, status FROM pembayaran_kos WHERE 1=1");
        // where 1=1 biar bisa pake AND secara dinamis tanpa ngecek 
        boolean filterStatus = (statusFilter != null && statusFilter != StatusPembayaran.SEMUA);
        boolean filterTanggal = (tanggalFilter != null);

        if (filterStatus) {
            sql.append(" AND status = ?");
        }
        if (filterTanggal) {
            sql.append(" AND tanggal = ?");
        }
        sql.append(" ORDER BY id");

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int idx = 1; // buat ngatur urutan nomor default nya 1
            if (filterStatus) {
                ps.setString(idx++, statusFilter.name()); // mengubah enum Status pembayran menjadi teks
            }
            if (filterTanggal) {
                ps.setDate(idx++, Date.valueOf(tanggalFilter));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    StatusPembayaran st = StatusPembayaran.valueOf(rs.getString("status").trim().toUpperCase());
                    // buat ngubah teks >enum
                    Date tgl = rs.getDate("tanggal");
                    hasil.add(new PembayaranKos(
                            rs.getInt("id"),
                            rs.getString("nama_penghuni"),
                            rs.getString("kamar"),
                            rs.getString("jenis"),
                            rs.getLong("nominal"),
                            tgl != null ? tgl.toLocalDate() : null,
                            st
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil data pembayaran: " + e.getMessage(), e);
        }
        return hasil;
    }

    public void terimaPembayaran(PembayaranKos bayar) {
        if (bayar != null) {
            bayar.terima();
            updateStatusDatabase(bayar, null); // ngubah status objek pembayaran objek trs diseimpen di updateStatusDatabase
        }
    }

    public void tolakPembayaran(PembayaranKos bayar, String alasanPenolakan) {
        if (bayar != null) {
            bayar.tolak();
            updateStatusDatabase(bayar, alasanPenolakan);
        }
    }

    private void updateStatusDatabase(PembayaranKos bayar, String alasanPenolakan) {
        String sql = "UPDATE pembayaran_kos SET status = ?, alasan_penolakan = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bayar.getStatus().name());
            if (alasanPenolakan == null || alasanPenolakan.trim().isEmpty()) {
                ps.setNull(2, java.sql.Types.VARCHAR);
            } else {
                ps.setString(2, alasanPenolakan.trim());
            }
            ps.setInt(3, bayar.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal memperbarui status pembayaran: " + e.getMessage(), e);
        }
    }

    public String formatRupiah(long amount) {
        return "Rp. " + String.format("%,d", amount).replace(',', '.');
    }

    public String formatTanggal(LocalDate date) {
        return date == null ? "" : date.format(formatterTanggal);
    }
}
