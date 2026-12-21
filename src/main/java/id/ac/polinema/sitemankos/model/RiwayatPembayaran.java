/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

/**
 *
 * @author hp
 */
public class RiwayatPembayaran {
    private String idTransaksi;
    private String tanggal;
    private double nominal;
    private String status;
    // enkapsulasi
    public RiwayatPembayaran(String idTransaksi, String tanggal, double nominal, String status) {
        this.idTransaksi = idTransaksi;
        this.tanggal = tanggal;
        this.nominal = nominal;
        this.status = status;
}
    // getter
    public String getIdTransaksi() {
        return idTransaksi;
    }

    public String getTanggal() {
        return tanggal;
    }

    public double getNominal() {
        return nominal;
    }

    public String getStatus() {
        return status;
    }

    // Akan di-override oleh subclass (Polymorphism)
    public String getJenis() {
        return "Umum";
    }

    public String cetakStruk() {
        return "====== BUKTI PEMBAYARAN ======\n"
             + "ID Transaksi : " + idTransaksi + "\n"
             + "Tanggal      : " + tanggal + "\n"
             + "Jenis        : " + getJenis() + "\n"
             + "Nominal      : Rp " + String.format("%,.0f", nominal) + "\n"
             + "Status       : " + status.toUpperCase() + "\n"
             + "==============================\n";
    }
}
