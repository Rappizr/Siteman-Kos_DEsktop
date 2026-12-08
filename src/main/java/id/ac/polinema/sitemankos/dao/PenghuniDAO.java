package id.ac.polinema.sitemankos.dao;

import id.ac.polinema.sitemankos.model.Penghuni;
import java.util.List;

/**
 * Interface DAO for Penghuni - SOLID ISP & DIP
 */
public interface PenghuniDAO {
    List<Penghuni> ambilSemua();
    Penghuni ambilById(int id);
    void tambah(Penghuni penghuni);
    void ubah(Penghuni penghuni);
    void hapus(int id);
}
