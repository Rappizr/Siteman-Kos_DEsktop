/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.polinema.sitemankos.dao;

import id.ac.polinema.sitemankos.model.PeraturanKos;
import java.util.List;

public interface PeraturanDAO {
    List<PeraturanKos> ambilSemua();
    void tambah(PeraturanKos peraturan);
    void ubah(PeraturanKos peraturan);
    void hapus(int id);
}
