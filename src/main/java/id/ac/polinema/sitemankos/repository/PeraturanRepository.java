package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.PeraturanDAO;
import id.ac.polinema.sitemankos.model.PeraturanKos;
import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PeraturanRepository implements PeraturanDAO {

    @Override
    public List<PeraturanKos> ambilSemua() {
        List<PeraturanKos> list = new ArrayList<>();
        String sql = "SELECT id, nama_peraturan, deskripsi FROM peraturan_kos ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new PeraturanKos(
                        rs.getInt("id"),
                        rs.getString("nama_peraturan"),
                        rs.getString("deskripsi")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil data peraturan: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public void tambah(PeraturanKos peraturan) {
        String sql = "INSERT INTO peraturan_kos (nama_peraturan, deskripsi) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, peraturan.getNamaPeraturan());
            ps.setString(2, peraturan.getDeskripsi());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    peraturan.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah peraturan: " + e.getMessage(), e);
        }
    }

    @Override
    public void ubah(PeraturanKos peraturanBaru) {
        String sql = "UPDATE peraturan_kos SET nama_peraturan = ?, deskripsi = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, peraturanBaru.getNamaPeraturan());
            ps.setString(2, peraturanBaru.getDeskripsi());
            ps.setInt(3, peraturanBaru.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah peraturan: " + e.getMessage(), e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM peraturan_kos WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus peraturan: " + e.getMessage(), e);
        }
    }
}
