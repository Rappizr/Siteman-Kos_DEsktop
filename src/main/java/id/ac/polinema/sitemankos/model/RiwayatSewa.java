/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

import java.time.LocalDate;
/**
 *
 * @author hp
 */
public class RiwayatSewa {
    //enkapsulasi
    //final= gabisa diubah
    private final String namaPenghuni;
    private final String nomorKamar;
    private final long nominal;
    private final LocalDate tanggal;

    public RiwayatSewa(String namaPenghuni, String nomorKamar, long nominal, LocalDate tanggal) {
        this.namaPenghuni = namaPenghuni;
        this.nomorKamar = nomorKamar;
        this.nominal = nominal;
        this.tanggal = tanggal;
    }

    //getter 
    public String getNamaPenghuni() {
        return namaPenghuni;
    }

    public String getNomorKamar() {
        return nomorKamar;
    }

    public long getNominal() {
        return nominal;
    }
    
    public LocalDate getTanggal() {
        return tanggal;
    }
}
