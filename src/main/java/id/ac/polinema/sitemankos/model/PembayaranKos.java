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
public class PembayaranKos {
    private int id;
    private final String namaPenghuni;
    private final String kamar;
    private final String jenis;
    private final long nominal;
    private final LocalDate tanggal;
    private StatusPembayaran status;
    
    public PembayaranKos(String namaPenghuni, String kamar, String jenis,
                         long nominal, LocalDate tanggal, StatusPembayaran status) {
        this(0, namaPenghuni, kamar, jenis, nominal, tanggal, status);
    }

    public PembayaranKos(int id, String namaPenghuni, String kamar, String jenis,
                         long nominal, LocalDate tanggal, StatusPembayaran status) {
        this.id = id;
        this.namaPenghuni = namaPenghuni;
        this.kamar = kamar;
        this.jenis = jenis;
        this.nominal = nominal;
        this.tanggal = tanggal;
        this.status = (status == null || status == StatusPembayaran.SEMUA)
                ? StatusPembayaran.PENDING
                : status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getNamaPenghuni() {
        return namaPenghuni;
    }

    public String getKamar() {
        return kamar;
    }

    public String getJenis() {
        return jenis;
    }

    public long getNominal() {
        return nominal;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public StatusPembayaran getStatus() {
        return status;
    }

    public void terima() {
        this.status = StatusPembayaran.DITERIMA;
    }

    public void tolak() {
        this.status = StatusPembayaran.DITOLAK;
    }

}


