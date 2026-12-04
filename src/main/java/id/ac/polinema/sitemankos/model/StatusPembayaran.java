/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.model;

/**
 *
 * @author hp
 */
public enum StatusPembayaran {
    SEMUA("Semua"),
    PENDING("Pending"),
    DITERIMA("Diterima"),
    DITOLAK("Ditolak");
    
    private final String label;

    private StatusPembayaran(String label) {
        this.label = label;
    }
    
    public String getLabel() {
        return label;
    }
    
    public static StatusPembayaran fromLabel(String text) {
        if (text == null) {
            return SEMUA;
        }
        for (StatusPembayaran s : values()) {
            if (s.label.equalsIgnoreCase(text.trim())) {
                return s;
            }
        }
        return SEMUA;
    
    }
}
