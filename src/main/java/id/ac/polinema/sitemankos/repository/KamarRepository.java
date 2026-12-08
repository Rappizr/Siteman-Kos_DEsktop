package id.ac.polinema.sitemankos.repository;

import id.ac.polinema.sitemankos.dao.KamarDAO;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.KamarStandar;
import id.ac.polinema.sitemankos.model.KamarVIP;
import id.ac.polinema.sitemankos.model.StatusKamar;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Repository dengan Collection (ArrayList) + Singleton pattern
 * agar data kamar shared antar window UI.
 * SOLID: Single Responsibility (hanya data access)
 */
public class KamarRepository implements KamarDAO {
    private static KamarRepository instance;

    private final List<Kamar> daftarKamar = new ArrayList<>();
    private int idOtomatis = 1;

    private KamarRepository() {
        // Data awal contoh (polymorphism: campuran Standar & VIP)
        tambah(new KamarStandar(0, "A01", 750000));
        tambah(new KamarStandar(0, "A02", 750000));
        tambah(new KamarVIP(0, "B01", 1200000));
        tambah(new KamarStandar(0, "A03", 800000));
    }

    public static synchronized KamarRepository getInstance() {
        if (instance == null) {
            instance = new KamarRepository();
        }
        return instance;
    }

    @Override
    public List<Kamar> ambilSemua() {
        return new ArrayList<>(daftarKamar); // defensive copy
    }

    @Override
    public List<Kamar> ambilKamarKosong() {
        return daftarKamar.stream()
                .filter(Kamar::isKosong)
                .collect(Collectors.toList());
    }

    @Override
    public Kamar ambilById(int id) {
        return daftarKamar.stream()
                .filter(k -> k.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Kamar ambilByNomor(String nomorKamar) {
        if (nomorKamar == null) return null;
        String key = nomorKamar.trim().toUpperCase();
        return daftarKamar.stream()
                .filter(k -> k.getNomorKamar().equalsIgnoreCase(key))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void tambah(Kamar kamar) {
        kamar.setId(idOtomatis++);
        daftarKamar.add(kamar);
    }

    @Override
    public void ubah(Kamar kamarBaru) {
        for (int i = 0; i < daftarKamar.size(); i++) {
            if (daftarKamar.get(i).getId() == kamarBaru.getId()) {
                daftarKamar.set(i, kamarBaru);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftarKamar.removeIf(k -> k.getId() == id);
    }
}
