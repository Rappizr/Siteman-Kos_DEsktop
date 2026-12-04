/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.repository;

    import id.ac.polinema.sitemankos.dao.PeraturanDAO;
    import id.ac.polinema.sitemankos.model.PeraturanKos;
    import java.util.ArrayList;
    import java.util.List;

public class PeraturanRepository implements PeraturanDAO {
    private final List<PeraturanKos> daftarPeraturan = new ArrayList<>();
    private int idOtomatis = 1;
    
    public PeraturanRepository() {
        tambah(new PeraturanKos(0, "Aturan Merokok & Keamanan", "Buang puntung rokok di asbak dalam keadaan mati."));
        tambah(new PeraturanKos(0, "Kebersihan Kamar", "Buanglah sampah pada tempat sampah yang telah disediakan."));
        tambah(new PeraturanKos(0, "Tamu", "Maksimal bertamu sampai pukul 22.00 WIB."));
    }

    @Override
    public List<PeraturanKos> ambilSemua() {
        return new ArrayList<>(daftarPeraturan);
    }

    @Override
    public void tambah(PeraturanKos peraturan) {
        peraturan.setId(idOtomatis++);
        daftarPeraturan.add(peraturan);
    }

    @Override
    public void ubah(PeraturanKos peraturanBaru) {
        for (PeraturanKos item : daftarPeraturan) {
            if (item.getId() == peraturanBaru.getId()) {
                item.setNamaPeraturan(peraturanBaru.getNamaPeraturan());
                item.setDeskripsi(peraturanBaru.getDeskripsi());
                break;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftarPeraturan.removeIf(item -> item.getId() == id);
    }
}
