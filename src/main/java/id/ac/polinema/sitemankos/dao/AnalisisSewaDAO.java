/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.dao;
import id.ac.polinema.sitemankos.model.RiwayatSewa;
import id.ac.polinema.sitemankos.repository.AnalisisSewaRepository;
import id.ac.polinema.sitemankos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author hp
 */
public class AnalisisSewaDAO implements  AnalisisSewaRepository { //menerapkan interface
    @Override
    public List<RiwayatSewa> findAll() {
        return findByTanggal(null);
    }

    @Override
    public List<RiwayatSewa> findByTanggal(LocalDate tanggalFilter) {
    List<RiwayatSewa> hasil = new ArrayList<>();
    String sql = (tanggalFilter == null)
            ? "SELECT nama_penghuni, kamar AS nomor_kamar, nominal, tanggal " +
              "FROM pembayaran_kos " + //(? :) itu operator ternary /if else
              "WHERE UPPER(status) IN ('DITERIMA', 'LUNAS') " +
              "ORDER BY tanggal DESC, id DESC"
            : "SELECT nama_penghuni, kamar AS nomor_kamar, nominal, tanggal " +
              "FROM pembayaran_kos " +
              "WHERE UPPER(status) IN ('DITERIMA', 'LUNAS') AND tanggal = ? " +
              "ORDER BY tanggal DESC, id DESC";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        if (tanggalFilter != null) {
            ps.setDate(1, Date.valueOf(tanggalFilter));
        }

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Date tgl = rs.getDate("tanggal");
                hasil.add(new RiwayatSewa(
                        rs.getString("nama_penghuni"),
                        rs.getString("nomor_kamar"),
                        rs.getLong("nominal"),
                        tgl != null ? tgl.toLocalDate() : null
                        //Pengecekan aman supaya tidak kena NullPointerException kalau kolom tanggal di database kosong.
                ));
            }
        }
    } catch (SQLException e) {
        throw new RuntimeException("Gagal mengambil data riwayat sewa: " + e.getMessage(), e);
    }

    return hasil;
}

    @Override 
    public long hitungTotalPemasukkan(List<RiwayatSewa> data) {
        long total = 0L;
        if (data == null) {
            return total;
        }
        for (RiwayatSewa item : data) {
            total += item.getNominal();
        }
        return total;
    }
}
