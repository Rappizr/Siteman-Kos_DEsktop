/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

public class PeraturanKos {
   private int id;
   private String namaPeraturan;
   private String deskripsi;

    public PeraturanKos() {
    }

    public PeraturanKos(int id, String namaPeraturan, String deskripsi) {
        setId(id);
        setNamaPeraturan(namaPeraturan);
        setDeskripsi(deskripsi);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID tidak boleh negatif");
        }
        this.id = id;
    }

    public String getNamaPeraturan() {
        return namaPeraturan;
    }

    public void setNamaPeraturan(String namaPeraturan) {
        if (namaPeraturan == null || namaPeraturan.trim().isEmpty()) {
            throw new IllegalArgumentException("Peraturan tidak boleh kosong");
        }
        this.namaPeraturan = namaPeraturan.trim();
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        if (deskripsi == null || deskripsi.trim().isEmpty()) {
            throw new IllegalArgumentException("Deskripsi peraturan tidak boleh kosong");
        }
        this.deskripsi = deskripsi.trim();
    } 
    
    @Override
    public String toString() {
        return id + " - " + namaPeraturan;
    }
}
