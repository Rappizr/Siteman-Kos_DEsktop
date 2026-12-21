package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.repository.TagihanRepository;
import java.sql.SQLException;
import java.util.List;

public class TagihanController {

    private final TagihanRepository repo = new TagihanRepository();

    public Object[] ambilDetailKamar(String noKamar) throws SQLException {
        return repo.getDetailKamar(noKamar);
    }

    public List<Object[]> ambilDaftarTagihan(String noKamar) throws SQLException {
        return repo.getDaftarTagihanSewa(noKamar);
    }

    public Object[] ambilInfoRekeningDanHarga(String noKamar) throws SQLException {
        return repo.getInfoPembayaran(noKamar);
    }

    public void kirimPengajuanBayar(String namaPenghuni, String noKamar, long nominal) throws SQLException {
        repo.ajukanPembayaran(namaPenghuni, noKamar, nominal);
    }
    
    public boolean adaTagihanPending(String noKamar) throws SQLException {
        return repo.adaTagihanPending(noKamar);
    }
    
    public boolean adaTagihanAktif(String noKamar) throws java.sql.SQLException {
        return repo.adaTagihanAktif(noKamar);
}
}