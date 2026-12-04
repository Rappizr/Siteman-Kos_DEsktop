/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.UI.pemilik;

/**
 *
 * @author hp
 */
class RiwayatSewa {
    private final String namaPenghuni;
    private final String nomorKamar;
    private final long nominal;

    public RiwayatSewa(String namaPenghuni, String nomorKamar, long nominal) {
        this.namaPenghuni = namaPenghuni;
        this.nomorKamar = nomorKamar;
        this.nominal = nominal;
    }

    public String getNamaPenghuni() {
        return namaPenghuni;
    }

    public String getNomorKamar() {
        return nomorKamar;
    }

    public long getNominal() {
        return nominal;
    }
}

class RekapSewa {
    private final java.util.List<RiwayatSewa> daftarSewa = new java.util.ArrayList<>();

    public void tambahRiwayat(RiwayatSewa item) {
        if (item != null) {
            daftarSewa.add(item);
        }
    }

    public java.util.List<RiwayatSewa> getDaftarSewa() {
        return daftarSewa;
    }

    public long hitungTotalPemasukkan() {
        long total = 0L;
        for (RiwayatSewa item : daftarSewa) {
            total += item.getNominal();
        }
        return total;
    }

    public String formatRupiah(long amount) {
        return "Rp. " + String.format("%,d", amount).replace(',', '.');
    }
}
