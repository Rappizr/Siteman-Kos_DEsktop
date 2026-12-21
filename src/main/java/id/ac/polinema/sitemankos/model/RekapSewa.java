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
 * RekapSewa dengan PostgreSQL dan PreparedStatement.
 */
public class RekapSewa {
    private final DateTimeFormatter formatterTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    // menyimpan format tanggal indonesia
    public List<RiwayatSewa> getDaftarSewa() {
        return filterByTanggal(null); // untuk mengambil semua data tanggal
    }

    public List<RiwayatSewa> filterByTanggal(LocalDate tanggalFilter) {
        List<RiwayatSewa> hasil = new ArrayList<>();
        String sql = (tanggalFilter == null)
                ? "SELECT nama_penghuni, kamar AS nomor_kamar, nominal, tanggal "
                + "FROM pembayaran_kos "
                + "WHERE UPPER(status) IN ('DITERIMA', 'LUNAS') "
                + "ORDER BY tanggal DESC, id DESC"
                : "SELECT nama_penghuni, kamar AS nomor_kamar, nominal, tanggal "
                + "FROM pembayaran_kos "
                + "WHERE UPPER(status) IN ('DITERIMA', 'LUNAS') AND tanggal = ? "
                + "ORDER BY tanggal DESC, id DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (tanggalFilter != null) {
                ps.setDate(1, Date.valueOf(tanggalFilter));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Date tgl = rs.getDate("tanggal");
                    hasil.add(new RiwayatSewa(
                            rs.getString("nama_penghuni"),
                            rs.getString("nomor_kamar"),
                            rs.getLong("nominal"),
                            tgl != null ? tgl.toLocalDate() : null
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil data riwayat sewa: " + e.getMessage(), e);
        }
        return hasil;
    }

    public long hitungTotalPemasukkan() {
        return hitungTotalPemasukkan(getDaftarSewa());
    } // overloading 

    public long hitungTotalPemasukkan(List<RiwayatSewa> data) {
        long total = 0L;
        if (data == null) {
            return total;
        }
        for (RiwayatSewa item : data) {
            total += item.getNominal();
        }
        return total;
    }

    public String formatRupiah(long amount) {
        return "Rp. " + String.format("%,d", amount).replace(',', '.');
    } // string format mengubah koma ribuan diganti jdi titik

    public String formatTanggal(LocalDate date) {
        return date == null ? "" : date.format(formatterTanggal);
    }
}