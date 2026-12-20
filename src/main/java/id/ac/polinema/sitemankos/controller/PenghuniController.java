package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.dao.PenghuniDAO;
import id.ac.polinema.sitemankos.model.Penghuni;
import id.ac.polinema.sitemankos.repository.PenghuniRepository;
import id.ac.polinema.sitemankos.repository.TagihanRepository;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller Penghuni - SRP + Exception handling
 */
public class PenghuniController {
    private final PenghuniDAO repository;
    private final KamarController kamarController;
    private final TagihanRepository tagihanRepository;

    public PenghuniController() {
        this.repository = PenghuniRepository.getInstance();
        this.kamarController = new KamarController();
        this.tagihanRepository = new TagihanRepository();
    }

    public PenghuniController(PenghuniDAO repository, KamarController kamarController) {
        this.repository = repository;
        this.kamarController = kamarController;
        this.tagihanRepository = new TagihanRepository();
    }

    public List<Penghuni> ambilSemuaPenghuni() {
        return repository.ambilSemua();
    }

    public Penghuni ambilPenghuniByNomorKamar(String nomorKamar) {
        if (nomorKamar == null) return null;
        return repository.ambilSemua().stream()
                .filter(p -> nomorKamar.equalsIgnoreCase(p.getNoKamar()))
                .findFirst()
                .orElse(null);
    }

    /**
     * Tambah penghuni + assign ke kamar kosong + buat tagihan awal otomatis.
     * Exception jika data tidak valid atau kamar tidak tersedia.
     */
    public void tambahPenghuni(String nama, String noWa, String email, String pin, String nomorKamar) {
        validasiInput(nama, noWa, email, pin, nomorKamar);

        // Simpan penghuni (overloading method di repository)
        if (repository instanceof PenghuniRepository) {
            ((PenghuniRepository) repository).tambah(nama, noWa, email, pin, nomorKamar);
        } else {
            repository.tambah(new Penghuni(0, nama, noWa, email, pin, nomorKamar));
        }

        // Assign ke kamar (set status kamar menjadi TERISI)
        kamarController.setPenghuniKeKamar(nomorKamar);

        // Otomatis buat tagihan sewa bulan pertama (BELUM_BAYAR)
        try {
            tagihanRepository.buatTagihanAwal(nama, nomorKamar);
        } catch (SQLException e) {
            throw new RuntimeException("Penghuni tersimpan, tetapi gagal membuat tagihan awal: " + e.getMessage(), e);
        }
    }

    public void hapusPenghuni(int id) {
        Penghuni p = repository.ambilById(id);
        if (p == null) {
            throw new IllegalArgumentException("Penghuni tidak ditemukan");
        }
        // Kosongkan kamarnya
        kamarController.kosongkanKamar(p.getNoKamar());
        repository.hapus(id);
    }

    private void validasiInput(String nama, String noWa, String email, String pin, String nomorKamar) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama penghuni tidak boleh kosong");
        }
        if (noWa == null || noWa.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor WA tidak boleh kosong");
        }
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("Email tidak valid");
        }
        if (pin == null || pin.trim().length() < 4) {
            throw new IllegalArgumentException("PIN minimal 4 karakter");
        }
        if (nomorKamar == null || nomorKamar.trim().isEmpty()) {
            throw new IllegalArgumentException("Pilih kamar kosong terlebih dahulu");
        }
    }
}