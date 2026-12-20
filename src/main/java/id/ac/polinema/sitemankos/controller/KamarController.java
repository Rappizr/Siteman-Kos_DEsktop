package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.dao.KamarDAO;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.StatusKamar;
import id.ac.polinema.sitemankos.repository.KamarRepository;
import java.util.List;

/**
 * Controller - mengelola logika bisnis dan validasi untuk entitas Kamar.
 */
public class KamarController {
    private final KamarDAO repository;

    public KamarController() {
        this.repository = KamarRepository.getInstance();
    }

    public KamarController(KamarDAO repository) {
        this.repository = repository;
    }

    public List<Kamar> getSemuaKamar() {
        return repository.getSemuaKamar();
    }

    public List<Kamar> getKamarKosong() {
        return repository.getSemuaKamarKosong();
    }

    public void addKamar(String nomorKamar, double harga) {
        validasiNomorUnik(nomorKamar);
        Kamar kamar = new Kamar(0, nomorKamar, harga);
        repository.addKamar(kamar);
    }

    public void editKamar(Kamar kamar) {
        repository.editKamar(kamar);
    }

    public void deleteKamar(int id) {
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
