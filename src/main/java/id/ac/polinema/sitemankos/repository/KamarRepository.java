package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.KamarDAO;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.KamarStandar;
import id.ac.polinema.sitemankos.model.KamarVIP;
import id.ac.polinema.sitemankos.model.StatusKamar;
import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository Kamar dengan PostgreSQL dan PreparedStatement + Singleton pattern.
 */
public class KamarRepository implements KamarDAO {
    private static KamarRepository instance;

    private KamarRepository() {
    }

    public static synchronized KamarRepository getInstance() {
        if (instance == null) {
            instance = new KamarRepository();
        }
        return instance;
    }

    private Kamar mapRowToKamar(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String nomor = rs.getString("nomor_kamar");
        String tipe = rs.getString("tipe");
        String statusStr = rs.getString("status");
        double harga = rs.getDouble("harga_bulanan");

        Kamar kamar = "VIP".equalsIgnoreCase(tipe)
                ? new KamarVIP(id, nomor, harga)
                : new KamarStandar(id, nomor, harga);
        if (statusStr != null) {
            kamar.setStatus(StatusKamar.valueOf(statusStr.trim().toUpperCase()));
        }
        return kamar;
    }

    @Override
    public List<Kamar> ambilSemua() {
        List<Kamar> list = new ArrayList<>();
        String sql = "SELECT id, nomor_kamar, tipe, status, harga_bulanan FROM kamar ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRowToKamar(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil data kamar: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public List<Kamar> ambilKamarKosong() {
        List<Kamar> list = new ArrayList<>();
        String sql = "SELECT id, nomor_kamar, tipe, status, harga_bulanan FROM kamar WHERE status = ? ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, StatusKamar.KOSONG.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToKamar(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil kamar kosong: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public Kamar ambilById(int id) {
        String sql = "SELECT id, nomor_kamar, tipe, status, harga_bulanan FROM kamar WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToKamar(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil kamar by ID: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public Kamar ambilByNomor(String nomorKamar) {
        if (nomorKamar == null) return null;
        String sql = "SELECT id, nomor_kamar, tipe, status, harga_bulanan FROM kamar WHERE UPPER(nomor_kamar) = UPPER(?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nomorKamar.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToKamar(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil kamar by nomor: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public void tambah(Kamar kamar) {
        String sql = "INSERT INTO kamar (nomor_kamar, tipe, status, harga_bulanan) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, kamar.getNomorKamar());
            ps.setString(2, kamar.getTipeKamar());
            ps.setString(3, kamar.getStatus().name());
            ps.setDouble(4, kamar.getHargaBulanan());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    kamar.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah kamar: " + e.getMessage(), e);
        }
    }

    @Override
    public void ubah(Kamar kamarBaru) {
        String sql = "UPDATE kamar SET nomor_kamar = ?, tipe = ?, status = ?, harga_bulanan = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kamarBaru.getNomorKamar());
            ps.setString(2, kamarBaru.getTipeKamar());
            ps.setString(3, kamarBaru.getStatus().name());
            ps.setDouble(4, kamarBaru.getHargaBulanan());
            ps.setInt(5, kamarBaru.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah kamar: " + e.getMessage(), e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM kamar WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus kamar: " + e.getMessage(), e);
        }
    }
}
