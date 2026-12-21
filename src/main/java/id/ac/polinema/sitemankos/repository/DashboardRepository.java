package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardRepository {

    public long getTotalPendapatan() throws SQLException {
        String sql = "SELECT COALESCE(SUM(nominal), 0) AS total "
                   + "FROM pembayaran_kos WHERE UPPER(status) IN ('DITERIMA', 'LUNAS')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getLong("total");
            }
        }
        return 0;
    }

    public int getTotalKamar() throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM kamar";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    public int getTotalPenghuni() throws SQLException {
        String sql = "SELECT COUNT(*) AS total FROM penghuni";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }
}