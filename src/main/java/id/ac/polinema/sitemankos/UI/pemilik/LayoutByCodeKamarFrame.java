package id.ac.polinema.sitemankos.UI.pemilik;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Contoh menyusun panel kecil studi kasus dengan GridLayout lewat kode (Jobsheet 14 Langkah 3).
 */
public class LayoutByCodeKamarFrame extends JFrame {

    public LayoutByCodeKamarFrame() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Kamar"));
        panel.add(new JLabel("Nomor Kamar:"));
        panel.add(new JTextField(10));
        panel.add(new JLabel("Harga/Bulan:"));
        panel.add(new JTextField(10));
        add(panel);
        setTitle("Layout By Code - Kamar");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new LayoutByCodeKamarFrame().setVisible(true));
    }
}
