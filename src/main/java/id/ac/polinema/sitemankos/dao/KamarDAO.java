package id.ac.polinema.sitemankos.dao;

import id.ac.polinema.sitemankos.model.Kamar;
import java.util.List;

/**
 * Interface DAO - SOLID: Interface Segregation + Dependency Inversion
 */
public interface KamarDAO {
    List<Kamar> ambilSemua();
    List<Kamar> ambilKamarKosong();
    Kamar ambilById(int id);
    Kamar ambilByNomor(String nomorKamar);
    void tambah(Kamar kamar);
    void ubah(Kamar kamar);
    void hapus(int id);
}
