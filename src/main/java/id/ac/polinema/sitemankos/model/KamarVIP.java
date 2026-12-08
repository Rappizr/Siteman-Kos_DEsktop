package id.ac.polinema.sitemankos.model;

/**
 * Inheritance + Overriding: KamarVIP extends Kamar
 * Demonstrates different behavior via polymorphism
 */
public class KamarVIP extends Kamar {
    private static final double BIAYA_LAYANAN_VIP = 150000.0;

    public KamarVIP(int id, String nomorKamar, double hargaBulanan) {
        super(id, nomorKamar, hargaBulanan);
    }

    @Override
    public String getTipeKamar() {
        return "VIP";
    }

    @Override
    public double hitungBiayaSewa(int jumlahBulan) {
        if (jumlahBulan <= 0) {
            throw new IllegalArgumentException("Jumlah bulan harus positif");
        }
        // VIP: harga + biaya layanan ekstra per bulan
        return (getHargaBulanan() + BIAYA_LAYANAN_VIP) * jumlahBulan;
    }
}
