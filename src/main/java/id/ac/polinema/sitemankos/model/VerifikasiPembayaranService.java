/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author hp
 */
public class VerifikasiPembayaranService {
    private final List<PembayaranKos> daftarPembayaran = new ArrayList<>();
    private final DateTimeFormatter formatterTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public VerifikasiPembayaranService() {
        seedDataDummy();
    }
    
    private void seedDataDummy() {
        daftarPembayaran.add(new PembayaranKos(
                "Mukhammad", "1", "Sewa Bulanan", 500000L,
                LocalDate.of(2026, 10, 27), StatusPembayaran.PENDING));
        daftarPembayaran.add(new PembayaranKos(
                "Sesilla Ayu Ningrum", "2", "Sewa Bulanan", 500000L,
                LocalDate.of(2026, 10, 27), StatusPembayaran.PENDING));
        daftarPembayaran.add(new PembayaranKos(
                "Ridwan", "3", "Sewa Bulanan", 500000L,
                LocalDate.of(2026, 10, 25), StatusPembayaran.DITERIMA));
        daftarPembayaran.add(new PembayaranKos(
                "Mukhammad", "1", "Iuran Sampah & Listrik", 150000L,
                LocalDate.of(2026, 11, 2), StatusPembayaran.PENDING));
        daftarPembayaran.add(new PembayaranKos(
                "Sesilla Ayu Ningrum", "2", "Iuran Kebersihan", 100000L,
                LocalDate.of(2026, 10, 20), StatusPembayaran.DITOLAK));
    }
    
    public List<PembayaranKos> cariPembayaran(StatusPembayaran statusFilter, LocalDate tanggalFilter) {
        List<PembayaranKos> hasil = new ArrayList<>();
        for (PembayaranKos bayar : daftarPembayaran) {
            boolean cocokStatus = (statusFilter == null || statusFilter == StatusPembayaran.SEMUA)
                    || bayar.getStatus() == statusFilter;
            boolean cocokTanggal = (tanggalFilter == null)
                    || tanggalFilter.equals(bayar.getTanggal());

            if (cocokStatus && cocokTanggal) {
                hasil.add(bayar);
            }
        }
        return hasil;
    }
    
    public void terimaPembayaran(PembayaranKos bayar) {
        if (bayar != null) {
            bayar.terima();
        }
    }

    public void tolakPembayaran(PembayaranKos bayar) {
        if (bayar != null) {
            bayar.tolak();
        }
    }

    public String formatRupiah(long amount) {
        return "Rp. " + String.format("%,d", amount).replace(',', '.');
    }

    public String formatTanggal(LocalDate date) {
        return date == null ? "" : date.format(formatterTanggal);
    }
}
