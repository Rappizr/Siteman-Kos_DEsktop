/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.BayarSewaDAO;
import id.ac.polinema.sitemankos.model.PembayaranKos;
import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BayarSewaRepository implements BayarSewaDAO{
    @Override
    public long getHargaKamar(String nomorKamar) {
        String sql = "SELECT harga_bulanan FROM kamar WHERE LOWER(nomor_kamar) = LOWER(?) LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nomorKamar.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return (long) rs.getDouble("harga_bulanan");
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal ambil harga kamar: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public String getInfoRekeningPemilik() {
        String sql = "SELECT nama_bank, no_rekening, nama FROM pemilik LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getString("nama_bank") + " - "
                     + rs.getString("no_rekening") + " (a.n. "
                     + rs.getString("nama") + ")";
            }
        } catch (SQLException e) {
            System.err.println("Gagal ambil rekening pemilik: " + e.getMessage());
        }
        return "Rekening belum diatur";
    }

    @Override
    public boolean simpanPembayaran(PembayaranKos data) {
        String sql = "INSERT INTO pembayaran_kos (nama_penghuni, kamar, jenis, nominal, tanggal, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, data.getNamaPenghuni());
            ps.setString(2, data.getKamar());
            ps.setString(3, data.getJenis());
            ps.setLong(4, data.getNominal());
            ps.setDate(5, Date.valueOf(data.getTanggal()));
            ps.setString(6, data.getStatus().name());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal simpan pembayaran: " + e.getMessage());
            return false;
        }
    }
}
