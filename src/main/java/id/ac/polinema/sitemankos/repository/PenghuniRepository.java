package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.PenghuniDAO;
import id.ac.polinema.sitemankos.model.Penghuni;
import id.ac.polinema.sitemankos.util.DatabaseConnection;
<<<<<<< HEAD
import static id.ac.polinema.sitemankos.util.PasswordHasher.hash;
=======
import id.ac.polinema.sitemankos.util.PasswordHasher;
>>>>>>> 94ad251d1b7814426bbd4d20e5e3fa4847e31430
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository Penghuni dengan PostgreSQL dan PreparedStatement + Singleton.
 */
public class PenghuniRepository implements PenghuniDAO {
    private static PenghuniRepository instance;

    private PenghuniRepository() {
    }

    public static synchronized PenghuniRepository getInstance() {
        if (instance == null) {
            instance = new PenghuniRepository();
        }
        return instance;
    }
    

    private Penghuni mapRowToPenghuni(ResultSet rs) throws SQLException {
        return new Penghuni(
                rs.getInt("id"),
                rs.getString("nama"),
                rs.getString("no_wa"),
                rs.getString("email"),
                rs.getString("pin"),
                rs.getString("no_kamar")
        );
    }

    @Override
    public List<Penghuni> ambilSemua() {
        List<Penghuni> list = new ArrayList<>();
        String sql = "SELECT id, nama, no_wa, email, pin, no_kamar FROM penghuni ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRowToPenghuni(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil data penghuni: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public Penghuni ambilById(int id) {
        String sql = "SELECT id, nama, no_wa, email, pin, no_kamar FROM penghuni WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToPenghuni(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil penghuni by ID: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public void tambah(Penghuni penghuni) {
        tambah(penghuni.getNama(), penghuni.getNoWa(), penghuni.getEmail(), "123456", penghuni.getNoKamar());
    }

    /**
     * Overloading: tambah dengan parameter lengkap (termasuk pin)
     */
    public void tambah(String nama, String noWa, String email, String pin, String noKamar) {
        String sql = "INSERT INTO penghuni (nama, no_wa, email, pin, no_kamar) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nama);
            ps.setString(2, noWa);
            ps.setString(3, email);
<<<<<<< HEAD
            ps.setString(4, hash(pin));
=======
            ps.setString(4, PasswordHasher.hash(pin));
>>>>>>> 94ad251d1b7814426bbd4d20e5e3fa4847e31430
            ps.setString(5, noKamar);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah penghuni: " + e.getMessage(), e);
        }
    }

    @Override
    public void ubah(Penghuni penghuni) {
        String sql = "UPDATE penghuni SET nama = ?, no_wa = ?, email = ?, no_kamar = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, penghuni.getNama());
            ps.setString(2, penghuni.getNoWa());
            ps.setString(3, penghuni.getEmail());
            ps.setString(4, penghuni.getNoKamar());
            ps.setInt(5, penghuni.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah penghuni: " + e.getMessage(), e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM penghuni WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus penghuni: " + e.getMessage(), e);
        }
    }
}
