/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.dao.BayarSewaDAO;
import id.ac.polinema.sitemankos.model.PembayaranKos;
import id.ac.polinema.sitemankos.model.StatusPembayaran;
import id.ac.polinema.sitemankos.repository.BayarSewaRepository;
import java.time.LocalDate;

public class BayarSewaController {
    private final BayarSewaDAO repository;

    public BayarSewaController() {
        this.repository = new BayarSewaRepository();
    }

    public BayarSewaController(BayarSewaDAO repository) {
        this.repository = repository;
    }

    public long getHargaKamar(String nomorKamar) {
        if (nomorKamar == null || nomorKamar.trim().isEmpty()) {
            return 0;
        }
        return repository.getHargaKamar(nomorKamar);
    }

    public String infoRekening() {
        return repository.getInfoRekeningPemilik();
    }

    public String kirimPembayaran(String nama, String kamar, String nominalStr) {
        if (nama == null || kamar == null || kamar.trim().isEmpty()) {
            return "Data penghuni atau kamar tidak ditemukan!";
        }

        long nominal;
        try {
            nominal = Long.parseLong(nominalStr.replace(".", "").replace(",", "").trim());
        } catch (NumberFormatException e) {
            return "Nominal harus berupa angka!";
        }

        if (nominal <= 0) {
            return "Nominal pembayaran harus lebih dari Rp0!";
        }

        PembayaranKos data = new PembayaranKos(
                nama, kamar, "Sewa Bulanan", nominal,
                LocalDate.now(), StatusPembayaran.PENDING
        );

        boolean sukses = repository.simpanPembayaran(data);
        return sukses ? "OK" : "Tidak ada tagihan yang harus dibayar.";
    }
}
