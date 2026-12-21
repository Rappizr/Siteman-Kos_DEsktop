/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

import id.ac.polinema.sitemankos.UI.Penghuni.DashboardPenghuni;
import javax.swing.JOptionPane;
/**
 *
 * @author mukha
 * solid = L = liskov
 * 
 */
public class Penghuni extends User {
    private String noKamar;

    public Penghuni(int id, String nama, String noWa, String email, String pin, String noKamar) {
        super(id, nama, noWa, email, pin);
        this.noKamar = noKamar;
    }

    public String getNoKamar() {
        return noKamar;
    }

    @Override
    public String getRoleName() {
        return "Penghuni";
    }

    @Override
    public String getInfoHeader() {
        return nama + " - Kamar " + noKamar + " (" + getRoleName() + ")";
    }

    @Override
    public void bukaDashboard() {
        JOptionPane.showMessageDialog(null,
            "Login Berhasil!\nSelamat datang, " + getNama() + " - Kamar " + getNoKamar() + " (Penghuni)",
            "Dashboard Penghuni", JOptionPane.INFORMATION_MESSAGE);
        new DashboardPenghuni(this).setVisible(true);
    }
    
    @Override
    public boolean cocokDengan(String identifikasi) {
        if (identifikasi == null) return false;
        String key = identifikasi.trim();
        return key.equalsIgnoreCase(noKamar) || super.cocokDengan(key);
    }
}