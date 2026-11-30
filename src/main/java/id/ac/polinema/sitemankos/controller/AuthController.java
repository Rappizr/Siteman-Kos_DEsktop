/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.dao.AuthDAO;
import id.ac.polinema.sitemankos.model.User;
import id.ac.polinema.sitemankos.repository.AuthRepository;

/**
 *
 * @author mukha
 */
public class AuthController {
    private final AuthRepository authRepository = new AuthDAO();
    
    public User login(String peran, String noKamar, String pin) throws IllegalArgumentException {
        if ("Penghuni".equalsIgnoreCase(peran) && (noKamar == null || noKamar.isBlank())) {
            throw new IllegalArgumentException("Nomor Kamar wajib diisi!");
        }
        if (pin == null || !pin.matches("\\d{6}")) {
            throw new IllegalArgumentException("PIN harus terdiri dari 6 digit angka!");
        }

        User user = authRepository.login(noKamar, pin, peran);
        if (user == null) {
            throw new IllegalArgumentException("Data login atau PIN salah!");
        }
        if (!user.isAkunAktif()) {
            throw new IllegalArgumentException("Akun Anda berstatus FREEZE. Silakan hubungi Pemilik Kos.");
        }
        return user;
    }
}
