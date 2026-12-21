package id.ac.polinema.sitemankos.controller;

import id.ac.polinema.sitemankos.repository.DashboardRepository;
import java.sql.SQLException;

public class DashboardController {

    private final DashboardRepository repository = new DashboardRepository();

    /**
     * Mengembalikan array berisi:
     * [0] = totalPendapatan (long)
     * [1] = totalKamar (int)
     * [2] = totalPenghuni (int)
     */
    public Object[] ambilRingkasan() throws SQLException {
        return new Object[]{
            repository.getTotalPendapatan(),
            repository.getTotalKamar(),
            repository.getTotalPenghuni()
        };
    }
}