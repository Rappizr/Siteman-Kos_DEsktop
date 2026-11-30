/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.dao;


import id.ac.polinema.sitemankos.model.Pemilik;
import id.ac.polinema.sitemankos.model.Penghuni;
import id.ac.polinema.sitemankos.model.User;
import id.ac.polinema.sitemankos.repository.AuthRepository;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author mukha
 */
public class AuthDAO implements AuthRepository{
    private static final List<User> DATA_USER = new ArrayList<>();

    static {
        // Akun Pemilik
        DATA_USER.add(new Pemilik(1, "Joko Budi", "08883199088", "mukhammadraffi5@gmail.com", "000000", "BCA", "12345678"));
        // Akun Penghuni (Ketua Kost)
        DATA_USER.add(new Penghuni(1, "Mukhammad", "081234567890", "raffi@student.polinema.ac.id", "123456", "aktif", true, "1"));
        // Akun Penghuni Biasa
        DATA_USER.add(new Penghuni(2, "Sesilla Ayu Ningrum", "081298765432", "sesilla@gmail.com", "123456", "aktif", false, "2"));
        // Akun Penghuni Freeze (untuk uji validasi akun dibekukan)
        DATA_USER.add(new Penghuni(3, "Ridwan", "085711223344", "Ridwan@gmail.com", "123456", "freeze", false, "3"));
    }

// Overloading 1: Login berdasarkan role pilihan pengguna
    public User login(String identifier, String pin, String role) {
        for (User u : DATA_USER) {
            if ("Pemilik".equalsIgnoreCase(role) && u instanceof Pemilik) {
                if (u.validasiPin(pin)) {
                    return u;
                }
            } else if ("Penghuni".equalsIgnoreCase(role) && u instanceof Penghuni) {
                if (u.cocokDengan(identifier) && u.validasiPin(pin)) {
                    return u;
                }
            }
        }
        return null;
    }

    // Overloading 2: Login tanpa menyebutkan role
    public User login(String identifier, String pin) {
        User u = login(identifier, pin, "Pemilik");
        return (u != null) ? u : login(identifier, pin, "Penghuni");
    }
}
