/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.dao.PeraturanDAO;
import id.ac.polinema.sitemankos.model.PeraturanKos;
import id.ac.polinema.sitemankos.repository.PeraturanRepository;
import java.util.List;

public class PeraturanController {
    private final PeraturanDAO repository;
    
    public PeraturanController() {
        this.repository = new PeraturanRepository();
    }

    public PeraturanController(PeraturanDAO repository) {
        this.repository = repository;
    }

    public List<PeraturanKos> ambilSemuaPeraturan() {
        return repository.ambilSemua();
    }

    public void simpanPeraturan(String namaPeraturan, String deskripsi) {
        if (isPeraturanSudahAda(namaPeraturan, 0)) {
            throw new IllegalArgumentException("Peraturan \"" + namaPeraturan.trim() + "\" sudah ada.");
        }
        PeraturanKos dataBaru = new PeraturanKos(0, namaPeraturan, deskripsi);
        repository.tambah(dataBaru);
    }

    public void perbaruiPeraturan(int id, String namaPeraturan, String deskripsi) {
        if (isPeraturanSudahAda(namaPeraturan, id)) {
            throw new IllegalArgumentException("Peraturan \"" + namaPeraturan.trim() + "\" sudah ada!");
        }
        PeraturanKos dataUpdate = new PeraturanKos(id, namaPeraturan, deskripsi);
        repository.ubah(dataUpdate);
    }
    
    public boolean isPeraturanSudahAda(String namaPeraturan, int idKecuali) {
        if (namaPeraturan == null) {
            return false;
        }
        String target = namaPeraturan.trim();
        for (PeraturanKos item : repository.ambilSemua()) {
            if (item.getId() != idKecuali && item.getNamaPeraturan().trim().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public void hapusPeraturan(int id) {
        repository.hapus(id);
    }
}
