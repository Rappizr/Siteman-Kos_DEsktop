/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
public class RiwayatPembayaranRepository implements RiwayatPembayaranDAO{
    
    @Override
    public List<RiwayatPembayaran> getRiwayatByPenghuni(int penghuniId) {
        List<RiwayatPembayaran> hasil = new ArrayList<>();
    
        String sql = "SELECT pb.id, pb.tanggal_bayar, pb.nominal, pb.status_verifikasi, "
                   + "t.kategori_iuran_id, ki.nama_iuran "
                   + "FROM pembayaran pb "
                   + "JOIN tagihan t ON pb.tagihan_id = t.id "
                   + "JOIN penghuni_kamar pk ON t.penghuni_kamar_id = pk.id "
                   + "LEFT JOIN kategori_iuran ki ON t.kategori_iuran_id = ki.id "
                   + "WHERE pk.penghuni_id = ? "
                   + "ORDER BY pb.tanggal_bayar DESC, pb.id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, penghuniId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String idTrx   = "TRX-" + rs.getInt("id");
                String tanggal = rs.getString("tanggal_bayar");
                double nominal = rs.getDouble("nominal");
                String status  = rs.getString("status_verifikasi");
                Object katId   = rs.getObject("kategori_iuran_id");

                if (katId == null) {
                    hasil.add(new RiwayatPembayaranSewa(idTrx, tanggal, nominal, status));
                } else {
                    String namaIuran = rs.getString("nama_iuran");
                    hasil.add(new RiwayatPembayaranIuran(idTrx, tanggal, nominal, status, namaIuran));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil;
    }
}
