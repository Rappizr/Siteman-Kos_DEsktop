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
public class Pemilik extends User{
    private String namaBank;
    private String noRekening;
    
    public Pemilik(int id, String nama, String noWa, String email, String pin, String namaBank, String noRekening){
        super(id, nama, noWa, email, pin);
        this.namaBank = namaBank;
        this.noRekening = noRekening;
    }
    
    @Override
    public String getRoleName(){
        return "Pemilik Kos";
    }

    @Override
    public String getInfoHeader() {
        return nama + " (" + getRoleName() + ")";
    }

    @Override
    public boolean isAkunAktif() {
        return true;
    }

    @Override
    public void bukaDashboard() {
        JOptionPane.showMessageDialog(null,
                "Login Berhasil!\nSelamat Datang, " + getInfoHeader() + "\nRekening: " + namaBank + " - " + noRekening,
                "Dashboard Pemilik", JOptionPane.INFORMATION_MESSAGE);
    }
    
}
