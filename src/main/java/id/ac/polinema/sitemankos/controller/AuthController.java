package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.dao.AuthDAO;
import id.ac.polinema.sitemankos.model.User;
import id.ac.polinema.sitemankos.repository.AuthRepository;

/**
 * AuthController dengan Dependency Inversion (Constructor Injection)
 */
public class AuthController {
    private final AuthRepository authRepository;

    public AuthController() {
        this.authRepository = new AuthDAO();
    }

    // Constructor injection: DIP 
    public AuthController(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public User login(String peran, String noKamar, String pin) throws IllegalArgumentException {
        if ("Penghuni".equalsIgnoreCase(peran) && (noKamar == null || noKamar.trim().isEmpty())) {
            throw new IllegalArgumentException("Nomor Kamar wajib diisi!");
        }
        if (pin == null || !pin.matches("\\d{6}")) {
            throw new IllegalArgumentException("PIN harus terdiri dari 6 digit angka!");
        }

        User user = authRepository.login(noKamar, pin, peran);
        if (user == null) {
            throw new IllegalArgumentException("Data login atau PIN salah!");
        }
        return user;
    }
}