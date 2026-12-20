package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.dao.KamarDAO;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.KamarStandar;
import id.ac.polinema.sitemankos.model.KamarVIP;
import id.ac.polinema.sitemankos.model.StatusKamar;
import id.ac.polinema.sitemankos.repository.KamarRepository;
import java.util.List;

/**
 * Controller - SOLID: Single Responsibility + Dependency Inversion (depends on DAO interface)
 * Exception handling for business rules
 */
public class KamarController {
    private final KamarDAO repository;

    public KamarController() {
        this.repository = KamarRepository.getInstance();
    }

    // Constructor injection for testability (DIP)
    public KamarController(KamarDAO repository) {
        this.repository = repository;
    }

    public List<Kamar> ambilSemuaKamar() {
        return repository.getSemuaKamar();
    }

    public List<Kamar> ambilKamarKosong() {
        return repository.getSemuaKamarKosong();
    }

    /**
     * Overloading: tambah kamar Standar
     */
    public void tambahKamarStandar(String nomorKamar, double harga) {
        validasiNomorUnik(nomorKamar);
        Kamar kamar = new KamarStandar(0, nomorKamar, harga);
        repository.addKamar(kamar);
    }

    /**
     * Overloading: tambah kamar VIP
     */
    public void tambahKamarVIP(String nomorKamar, double harga) {
        validasiNomorUnik(nomorKamar);
        Kamar kamar = new KamarVIP(0, nomorKamar, harga);
        repository.addKamar(kamar);
    }

    /**
     * Method polimorfik: menerima tipe string lalu dispatch ke subclass yang tepat
     */
    public void tambahKamar(String tipe, String nomorKamar, double harga) {
        if (tipe == null) {
            throw new IllegalArgumentException("Tipe kamar harus diisi");
        }
        switch (tipe.trim().toUpperCase()) {
            case "STANDAR":
                tambahKamarStandar(nomorKamar, harga);
                break;
            case "VIP":
                tambahKamarVIP(nomorKamar, harga);
                break;
            default:
                throw new IllegalArgumentException("Tipe kamar tidak dikenal: " + tipe);
        }
    }

    public void hapusKamar(int id) {
        Kamar kamar = repository.getKamarById(id);
        if (kamar == null) {
            throw new IllegalArgumentException("Kamar dengan ID " + id + " tidak ditemukan");
        }
        if (!kamar.isKosong()) {
            throw new IllegalStateException("Tidak dapat menghapus kamar yang masih terisi penghuni");
        }
        repository.deleteKamar(id);
    }

    public void setPenghuniKeKamar(String nomorKamar) {
        Kamar kamar = repository.getKamarByNomor(nomorKamar);
        if (kamar == null) {
            throw new IllegalArgumentException("Kamar " + nomorKamar + " tidak ditemukan");
        }
        if (!kamar.isKosong()) {
            throw new IllegalStateException("Kamar " + nomorKamar + " sudah terisi");
        }
        kamar.setStatus(StatusKamar.TERISI);
        repository.editKamar(kamar);
    }

    public void kosongkanKamar(String nomorKamar) {
        Kamar kamar = repository.getKamarByNomor(nomorKamar);
        if (kamar != null) {
            kamar.setStatus(StatusKamar.KOSONG);
            repository.editKamar(kamar);
        }
    }

    private void validasiNomorUnik(String nomorKamar) {
        if (nomorKamar == null || nomorKamar.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor kamar tidak boleh kosong");
        }
        if (repository.getKamarByNomor(nomorKamar) != null) {
            throw new IllegalArgumentException("Nomor kamar \"" + nomorKamar.trim().toUpperCase() + "\" sudah terdaftar");
        }
    }
}
