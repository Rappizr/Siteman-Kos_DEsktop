/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

/**
 *
 * @author hp
 */
public class RiwayatPembayaranIuran extends RiwayatPembayaran {
    private String namaIuran;
    
    public RiwayatPembayaranIuran(String idTransaksi, String tanggal, double nominal, String status, String namaIuran) {
        super(idTransaksi, tanggal, nominal, status);
        this.namaIuran = namaIuran;
    }
    
    public String getNamaIuran() {
        return namaIuran;
    }

    @Override
    public String getJenis() {
        return "Iuran " + namaIuran;
    }
}
