/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.controller;
import id.ac.polinema.sitemankos.dao.RiwayatPembayaranDAO;
import id.ac.polinema.sitemankos.model.RiwayatPembayaran;
import id.ac.polinema.sitemankos.repository.RiwayatPembayaranRepository;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author hp
 */
public class RiwayatPembayaranController {
    private final RiwayatPembayaranDAO dao = new RiwayatPembayaranRepository(); //abstraksi pake interface

    public List<RiwayatPembayaran> getRiwayatFiltered(int penghuniId, String filterJenis) {
        List<RiwayatPembayaran> semua = dao.getRiwayatByPenghuni(penghuniId); // mengambil semua data dr penghuni
        List<RiwayatPembayaran> hasil = new ArrayList<>();

        for (RiwayatPembayaran p : semua) { //cek satu per satu
            if (filterJenis.equals("Semua") || p.getJenis().startsWith(filterJenis)) {
                hasil.add(p);
            }
        }
        return hasil;
    }

    public double hitungTotalLunas(List<RiwayatPembayaran> list) {
        double total = 0;
        for (RiwayatPembayaran p : list) {
            if (p.getStatus().equalsIgnoreCase("lunas") || p.getStatus().equalsIgnoreCase("diterima")) {
                total += p.getNominal();
            }
        }
        return total;
    }
}
