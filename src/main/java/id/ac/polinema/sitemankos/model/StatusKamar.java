package id.ac.polinema.sitemankos.model;

/**
 * Enum status kamar - exemplifies type-safe constant (encapsulation of state).
 */
public enum StatusKamar {
    KOSONG("Kosong"),
    TERISI("Terisi"),
    MAINTENANCE("Maintenance");

    private final String label;

    StatusKamar(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
