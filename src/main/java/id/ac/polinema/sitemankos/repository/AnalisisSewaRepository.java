/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.repository;
import id.ac.polinema.sitemankos.model.RiwayatSewa;
import java.time.LocalDate;
import java.util.List;
/**
 *
 * @author hp
 */
public interface AnalisisSewaRepository {
    List<RiwayatSewa> findAll();
    List<RiwayatSewa> findByTanggal(LocalDate tanggalFilter);
    long hitungTotalPemasukkan(List<RiwayatSewa> data);
}
