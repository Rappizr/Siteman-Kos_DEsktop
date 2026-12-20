/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.polinema.sitemankos.dao;
import id.ac.polinema.sitemankos.model.RiwayatPembayaran;
import java.util.List;
/**
 *
 * @author hp
 */
public interface RiwayatPembayaranDAO {
    List<RiwayatPembayaran> getRiwayatByPenghuni(int penghuniId);
}
