package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TagihanRepository {

public Object[] getDetailKamar(String noKamar) throws SQLException {
        String sql = "SELECT nomor_kamar, status, harga_bulanan "
                   + "FROM kamar WHERE LOWER(nomor_kamar) = LOWER(?) LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, noKamar.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Object[]{
                        rs.getString("nomor_kamar"),
                        rs.getString("status"),
                        rs.getDouble("harga_bulanan")
                    };
                }
            }
        }
        return null;
    }

    public List<Object[]> getDaftarTagihanSewa(String noKamar) throws SQLException {
        List<Object[]> list = new ArrayList<>();
        String sql = "SELECT tanggal, jenis, nominal, status "
                   + "FROM pembayaran_kos "
                   + "WHERE LOWER(kamar) = LOWER(?) AND jenis = 'Sewa Bulanan' "
                   + "WHERE LOWER(kamar) = LOWER(?) "
                   + "AND jenis = 'Sewa Bulanan' "
                   + "AND UPPER(status) NOT IN ('DITERIMA', 'LUNAS') "
                   + "ORDER BY tanggal DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, noKamar.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Object[]{
                        rs.getDate("tanggal"),
                        rs.getString("jenis"),
                        rs.getLong("nominal"),
                        rs.getString("status")
                    });
                }
            }
        }
        return list;
    }

    public Object[] getInfoPembayaran(String noKamar) throws SQLException {
        String sql = "SELECT k.harga_bulanan, p.nama_bank, p.no_rekening, p.nama AS nama_pemilik "
                   + "FROM kamar k CROSS JOIN pemilik p "
                   + "WHERE LOWER(k.nomor_kamar) = LOWER(?) LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, noKamar.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Object[]{
                        (long) rs.getDouble("harga_bulanan"),
                        rs.getString("nama_bank"),
                        rs.getString("no_rekening"),
                        rs.getString("nama_pemilik")
                    };
                }
            }
        }
        return null;
    }

public void ajukanPembayaran(String namaPenghuni, String noKamar, long nominal) throws SQLException {
        String sql = "UPDATE pembayaran_kos "
                   + "SET status = 'PENDING', tanggal = CURRENT_DATE "
                   + "WHERE LOWER(kamar) = LOWER(?) "
                   + "AND jenis = 'Sewa Bulanan' "
                   + "AND status IN ('BELUM_BAYAR', 'DITOLAK')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, noKamar.trim());
            ps.executeUpdate();
        }
    }
    
    public boolean adaTagihanPending(String noKamar) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pembayaran_kos "
                   + "WHERE LOWER(kamar) = LOWER(?) AND jenis = 'Sewa Bulanan' AND status = 'PENDING'";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, noKamar.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }
}