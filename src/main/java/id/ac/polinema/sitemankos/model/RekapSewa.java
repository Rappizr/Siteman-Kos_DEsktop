/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author hp
 */
public class RekapSewa {
    private final List<RiwayatSewa> daftarSewa = new ArrayList<>();
    private final DateTimeFormatter formatterTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public RekapSewa() {
        seedDataDummy();
    }
    
    private void seedDataDummy(){
        tambahRiwayat(new RiwayatSewa("Mukhammad", "1", 500000L, LocalDate.of(2026, 10, 27)));
        tambahRiwayat(new RiwayatSewa("Sesilla Ayu Ningrum", "2", 500000L, LocalDate.of(2026, 10, 27)));
        tambahRiwayat(new RiwayatSewa("Ridwan", "3", 500000L, LocalDate.of(2026, 10, 25)));
        tambahRiwayat(new RiwayatSewa("Mukhammad", "1", 500000L, LocalDate.of(2026, 11, 2)));
        tambahRiwayat(new RiwayatSewa("Sesilla Ayu Ningrum", "2", 500000L, LocalDate.of(2026, 11, 2)));
    }

    private void tambahRiwayat(RiwayatSewa riwayatSewa) {
        if (riwayatSewa != null) {
            daftarSewa.add(riwayatSewa);
        }
    }
    public List<RiwayatSewa> getDaftarSewa() {
        return daftarSewa;
    }
    
    public List<RiwayatSewa> filterByTanggal(LocalDate tanggalFilter) {
        if (tanggalFilter == null) {
            return new ArrayList<>(daftarSewa);
        }
        List<RiwayatSewa> hasil = new ArrayList<>();
        for (RiwayatSewa item : daftarSewa) {
            if (tanggalFilter.equals(item.getTanggal())) {
                hasil.add(item);
            }
        }
        return hasil;
    }

    public long hitungTotalPemasukkan() {
        return hitungTotalPemasukkan(daftarSewa);
    }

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

    public String formatRupiah(long amount) {
        return "Rp. " + String.format("%,d", amount).replace(',', '.');
    }

    public String formatTanggal(LocalDate date) {
        return date == null ? "" : date.format(formatterTanggal);
    }
}