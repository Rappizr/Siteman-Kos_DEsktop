package id.ac.polinema.sitemankos.dao;

import id.ac.polinema.sitemankos.model.Pemilik;
import id.ac.polinema.sitemankos.model.Penghuni;
import id.ac.polinema.sitemankos.model.User;
import id.ac.polinema.sitemankos.repository.AuthRepository;
import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import id.ac.polinema.sitemankos.util.PasswordHasher;

/**
 * AuthDAO dengan PostgreSQL dan PreparedStatement.
 */
public class AuthDAO implements AuthRepository {

    // Overloading 1: Login berdasarkan role pilihan pengguna
    @Override
    public User login(String identifier, String pin, String role) {
        if (pin == null) return null;

        if ("Pemilik".equalsIgnoreCase(role)) {
            String sql = "SELECT id, nama, no_wa, email, pin, nama_bank, no_rekening FROM pemilik WHERE pin = ? LIMIT 1";
            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, PasswordHasher.hash(pin));
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Pemilik(
                                rs.getInt("id"),
                                rs.getString("nama"),
                                rs.getString("no_wa"),
                                rs.getString("email"),
                                rs.getString("pin"),
                                rs.getString("nama_bank"),
                                rs.getString("no_rekening")
                        );
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Gagal login pemilik: " + e.getMessage(), e);
            }
        } else if ("Penghuni".equalsIgnoreCase(role)) {
            if (identifier == null) return null;
            String key = identifier.trim();
            String sql = "SELECT id, nama, no_wa, email, pin, no_kamar FROM penghuni "
                    + "WHERE (LOWER(email) = LOWER(?) OR no_wa = ? OR LOWER(no_kamar) = LOWER(?)) AND pin = ? LIMIT 1";
            try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, key);
                ps.setString(2, key);
                ps.setString(3, key);
                ps.setString(4, PasswordHasher.hash(pin));
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Penghuni(
                                rs.getInt("id"),
                                rs.getString("nama"),
                                rs.getString("no_wa"),
                                rs.getString("email"),
                                rs.getString("pin"),
                                rs.getString("no_kamar")
                        );
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException("Gagal login penghuni: " + e.getMessage(), e);
            }
        }
        return null;
    }

    // Overloading 2: Login tanpa menyebutkan role
    @Override
    public User login(String identifier, String pin) {
        User u = login(identifier, pin, "Pemilik");
        return (u != null) ? u : login(identifier, pin, "Penghuni");
    }
}
