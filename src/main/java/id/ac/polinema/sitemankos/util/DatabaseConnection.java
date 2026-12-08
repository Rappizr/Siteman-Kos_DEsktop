package id.ac.polinema.sitemankos.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility untuk koneksi ke database PostgreSQL.
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://nano-1.nurahost.com:5121/sitemankos_desktop";
    private static final String USER = "sitemankos_user_desktop";
    private static final String PASSWORD = "sitemankosdesktop";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Driver PostgreSQL tidak ditemukan", e);
        }
    }

    private DatabaseConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
