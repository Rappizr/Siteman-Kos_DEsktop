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

    public List<RiwayatSewa> getDaftarSewa() {
        return filterByTanggal(null);
    }

    public List<RiwayatSewa> filterByTanggal(LocalDate tanggalFilter) {
        List<RiwayatSewa> hasil = new ArrayList<>();
        String sql = (tanggalFilter == null)
                ? "SELECT nama_penghuni, nomor_kamar, nominal, tanggal FROM riwayat_sewa ORDER BY id"
                : "SELECT nama_penghuni, nomor_kamar, nominal, tanggal FROM riwayat_sewa WHERE tanggal = ? ORDER BY id";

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
    }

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
    }

    public String formatTanggal(LocalDate date) {
        return date == null ? "" : date.format(formatterTanggal);
    }
}
