package id.ac.polinema.sitemankos.model;

/**
 * Inheritance + Overriding: KamarStandar extends Kamar
 */
public class KamarStandar extends Kamar {

    public KamarStandar(int id, String nomorKamar, double hargaBulanan) {
        super(id, nomorKamar, hargaBulanan);
    }

    @Override
    public String getTipeKamar() {
        return "Standar";
    }

    @Override
    public double hitungBiayaSewa(int jumlahBulan) {
        if (jumlahBulan <= 0) {
            throw new IllegalArgumentException("Jumlah bulan harus positif");
        }
        // Standar: harga penuh tanpa tambahan
        return getHargaBulanan() * jumlahBulan;
    }
}
