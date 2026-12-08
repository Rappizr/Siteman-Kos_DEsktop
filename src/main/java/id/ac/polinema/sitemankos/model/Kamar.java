package id.ac.polinema.sitemankos.model;

/**
 * Abstract class Kamar - demonstrates Abstraction + Inheritance base.
 * Encapsulation via private fields + getters/setters with validation.
 * Polymorphism via abstract method hitungBiayaSewa() and getTipeKamar().
 */
public abstract class Kamar {
    private int id;
    private String nomorKamar;
    private StatusKamar status;
    private double hargaBulanan;

    public Kamar(int id, String nomorKamar, double hargaBulanan) {
        this.id = id;
        setNomorKamar(nomorKamar);
        this.status = StatusKamar.KOSONG;
        setHargaBulanan(hargaBulanan);
    }

    // --- Encapsulation: getters & setters with validation ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomorKamar() {
        return nomorKamar;
    }

    public void setNomorKamar(String nomorKamar) {
        if (nomorKamar == null || nomorKamar.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor kamar tidak boleh kosong");
        }
        this.nomorKamar = nomorKamar.trim().toUpperCase();
    }

    public double getHargaBulanan() {
        return hargaBulanan;
    }

    public void setHargaBulanan(double hargaBulanan) {
        if (hargaBulanan < 0) {
            throw new IllegalArgumentException("Harga bulanan tidak boleh negatif");
        }
        this.hargaBulanan = hargaBulanan;
    }

    public StatusKamar getStatus() {
        return status;
    }

    public void setStatus(StatusKamar status) {
        if (status == null) {
            throw new IllegalArgumentException("Status kamar tidak boleh null");
        }
        this.status = status;
    }

    public boolean isKosong() {
        return status == StatusKamar.KOSONG;
    }

    // --- Abstract methods (Abstraction + Polymorphism) ---
    public abstract String getTipeKamar();

    public abstract double hitungBiayaSewa(int jumlahBulan);

    // Overloading: hitungBiayaSewa with different parameters
    public double hitungBiayaSewa(int jumlahBulan, double diskonPersen) {
        if (diskonPersen < 0 || diskonPersen > 100) {
            throw new IllegalArgumentException("Diskon harus antara 0-100%");
        }
        double total = hitungBiayaSewa(jumlahBulan);
        return total - (total * diskonPersen / 100.0);
    }

    @Override
    public String toString() {
        return nomorKamar + " (" + getTipeKamar() + ") - " + status.getLabel();
    }
}
