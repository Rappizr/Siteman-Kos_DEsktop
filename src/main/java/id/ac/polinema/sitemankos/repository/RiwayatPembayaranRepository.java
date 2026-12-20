package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.RiwayatPembayaranDAO;
import id.ac.polinema.sitemankos.model.RiwayatPembayaran;
import id.ac.polinema.sitemankos.model.RiwayatPembayaranIuran;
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

    @Override
public List<RiwayatPembayaran> getRiwayatByPenghuni(int penghuniId) {
    List<RiwayatPembayaran> hasil = new ArrayList<>();

    String sql = "SELECT pk.id, " +
                 "       'TRX-' || pk.id AS id_transaksi, " +
                 "       pk.tanggal, " +
                 "       pk.jenis, " +
                 "       pk.nominal, " +
                 "       pk.status " +
                 "FROM pembayaran_kos pk " +
                 "JOIN penghuni p ON LOWER(pk.nama_penghuni) = LOWER(p.nama) " +
                 "WHERE p.id = ? " +
                 "ORDER BY pk.tanggal DESC, pk.id DESC";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, penghuniId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            String idTrx   = rs.getString("id_transaksi");
            String tanggal = rs.getString("tanggal");
            String jenis   = rs.getString("jenis");
            double nominal = rs.getDouble("nominal");
            String status  = rs.getString("status");

            if (jenis != null && jenis.toLowerCase().contains("sewa")) {
                hasil.add(new RiwayatPembayaranSewa(idTrx, tanggal, nominal, status));
            } else {
                String namaIuran = jenis != null ? jenis : "Iuran";
                hasil.add(new RiwayatPembayaranIuran(idTrx, tanggal, nominal, status, namaIuran));
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return hasil;
}
}