/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

/**
 *
 * @author hp
 */
public class RiwayatPembayaranSewa extends RiwayatPembayaran {
    public RiwayatPembayaranSewa(String idTransaksi, String tanggal, double nominal, String status) {
        super(idTransaksi, tanggal, nominal, status);
    }

    @Override
    public String getJenis() {
        return "Sewa Kamar";
    }
}
