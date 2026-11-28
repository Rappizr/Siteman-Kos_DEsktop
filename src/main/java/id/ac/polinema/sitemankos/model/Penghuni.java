/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;


import javax.swing.JOptionPane;
/**
 *
 * @author mukha
 */
public class Penghuni extends User {
    private String statusAkun;
    private boolean ketuaKos;
    private String noKamar;

    public Penghuni(int id, String nama, String noWa, String email, String pin, String statusAkun, boolean ketuaKos, String noKamar) {
        super(id, nama, noWa, email, pin);
        this.statusAkun = statusAkun;
        this.ketuaKos = ketuaKos;
        this.noKamar = noKamar;
    }

    @Override
    public String getRoleName() {
        return ketuaKos ? "Ketua Kost" : "Penghuni";
    }

    @Override
    public boolean isAkunAktif() {
        return !"freeze".equalsIgnoreCase(statusAkun);
    }

    @Override
    public String getInfoHeader() {
        return nama + " - Kamar " + noKamar + " (" + getRoleName() + ")";
    }

    @Override
    public void bukaDashboard() {
        JOptionPane.showMessageDialog(null,
            "Login Berhasil!\nSelamat datang, " + getInfoHeader(),
            "Dashboard Penghuni", JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public boolean cocokDengan(String identifikasi){
        if (identifikasi == null) return false;
        String key = identifikasi.trim();
        return key.equalsIgnoreCase(noKamar) || super.cocokDengan(key);
    }
}
