package id.ac.polinema.sitemankos.dao;

import id.ac.polinema.sitemankos.model.Kamar;
import java.util.List;

/**
 * Interface DAO - SOLID: Interface Segregation + Dependency Inversion
 */
public interface KamarDAO {
    List<Kamar> getSemuaKamar();
    List<Kamar> getSemuaKamarKosong();
    Kamar getKamarById(int id);
    Kamar getKamarByNomor(String nomorKamar);
    void addKamar(Kamar kamar);
    void editKamar(Kamar kamar);
    void deleteKamar(int id);
}
