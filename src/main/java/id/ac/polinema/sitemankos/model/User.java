/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

/**
 *
 * @author mukha
 */
public abstract class User implements Autentikasi {
    protected int id;
    protected String nama;
    protected String noWa;
    protected String email;
    protected String pin;
    
    public User(int id, String nama, String noWa, String email, String pin){
        if (pin == null || !pin.matches("\\d{6}")) {
            throw new IllegalArgumentException("PIN harus tepat 6 digit angka!");
        }
        this.id = id;
        this.nama = nama;
        this.noWa = noWa;
        this.email = email;
        this.pin = pin;
    }
    
    public boolean validasiPin(String inputPin){
        return inputPin !=null && inputPin.equals(pin);
    }
    
    public boolean validasiPin(int inputPinAngka){
        return validasiPin(String.format("%06d", inputPinAngka));
    }
    
    public boolean cocokDengan(String identifikasi){
        if(identifikasi == null) return false;
        String key = identifikasi.trim();
        return key.equalsIgnoreCase(email) || key.equals(noWa);
    }
    
    public int getId() {return id;}
    public String getNama() {return nama;}
    public String getNoWa() {return noWa;}
    public String getEmail() {return email;}
    public abstract String getInfoHeader();
}
