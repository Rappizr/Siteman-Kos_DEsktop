package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.RiwayatPembayaranDAO;
import id.ac.polinema.sitemankos.model.RiwayatPembayaran;
import id.ac.polinema.sitemankos.model.RiwayatPembayaranSewa;
import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author hp
 */
public class RiwayatPembayaranRepository implements RiwayatPembayaranDAO {
// implementasi interface
    @Override
    public List<RiwayatPembayaran> getRiwayatByPenghuni(int penghuniId) {
        List<RiwayatPembayaran> hasil = new ArrayList<>();

        String sql = "SELECT pk.id, " +
                     "       'TRX-' || pk.id AS id_transaksi, " + // penggabungan teks TRX 15 (||)
                     "       pk.tanggal, " +
                     "       pk.jenis, " +
                     "       pk.nominal, " +
                     "       pk.status " +
                     "FROM pembayaran_kos pk " + // dr tabel pembayran_kos
                     "JOIN penghuni p ON LOWER(pk.nama_penghuni) = LOWER(p.nama) " + // lower = biar ga sensitif besar/kecil huruf
                     "WHERE p.id = ? " +
                     "ORDER BY pk.tanggal DESC, pk.id DESC"; // urutkan yang paling terbaru

        try (Connection conn = DatabaseConnection.getConnection(); // menghubungkan ke database
             PreparedStatement ps = conn.prepareStatement(sql)) { //menyiapkan sql agar siap dieksekusi

            ps.setInt(1, penghuniId); // Mengisi tanda ? yang pertama (urutan ke-1) dengan nilai angka penghuniId.
            try (ResultSet rs = ps.executeQuery()) { //menjalankan query
                while (rs.next()) {
                    String idTrx   = rs.getString("id_transaksi"); //mengambil isi tiap kolom
                    String tanggal = rs.getString("tanggal");
                    String jenis   = rs.getString("jenis");
                    double nominal = rs.getDouble("nominal");
                    String status  = rs.getString("status");

                    if (jenis != null && jenis.toLowerCase().contains("sewa")) { // vaidasi klo jenis itu kosong apa ga
                        hasil.add(new RiwayatPembayaranSewa(idTrx, tanggal, nominal, status));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace(); // execption
        }
        return hasil;
    }
}