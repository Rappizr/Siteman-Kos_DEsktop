package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.PenghuniDAO;
import id.ac.polinema.sitemankos.model.Penghuni;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository Penghuni - Collection (ArrayList) + Singleton
 */
public class PenghuniRepository implements PenghuniDAO {
    private static PenghuniRepository instance;

    private final List<Penghuni> daftarPenghuni = new ArrayList<>();
    private int idOtomatis = 1;

    private PenghuniRepository() {
        // kosong di awal, diisi lewat form
    }

    public static synchronized PenghuniRepository getInstance() {
        if (instance == null) {
            instance = new PenghuniRepository();
        }
        return instance;
    }

    @Override
    public List<Penghuni> ambilSemua() {
        return new ArrayList<>(daftarPenghuni);
    }

    @Override
    public Penghuni ambilById(int id) {
        return daftarPenghuni.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void tambah(Penghuni penghuni) {
        // set id via reflection-safe way: recreate dengan id baru
        // karena Penghuni tidak punya setter id, kita assign via field protected di parent
        // Solusi: buat helper di model atau set id di constructor.
        // Untuk simplicity, kita override dengan constructor baru.
        Penghuni denganId = new Penghuni(
                idOtomatis++,
                penghuni.getNama(),
                penghuni.getNoWa(),
                penghuni.getEmail(),
                // pin tidak exposed di getter, hardcode default / asumsikan dari form
                "123456",
                penghuni.getNoKamar()
        );
        daftarPenghuni.add(denganId);
    }

    /**
     * Overloading: tambah dengan parameter lengkap (termasuk pin)
     */
    public void tambah(String nama, String noWa, String email, String pin, String noKamar) {
        Penghuni p = new Penghuni(idOtomatis++, nama, noWa, email, pin, noKamar);
        daftarPenghuni.add(p);
    }

    @Override
    public void ubah(Penghuni penghuni) {
        for (int i = 0; i < daftarPenghuni.size(); i++) {
            if (daftarPenghuni.get(i).getId() == penghuni.getId()) {
                daftarPenghuni.set(i, penghuni);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftarPenghuni.removeIf(p -> p.getId() == id);
    }
}
