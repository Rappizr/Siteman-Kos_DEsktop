package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.KamarController;
import id.ac.polinema.sitemankos.controller.PenghuniController;
import id.ac.polinema.sitemankos.model.Kamar;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Window baru (JDialog) untuk menambah penghuni.
 * Berisi form identitas + dropdown list kamar kosong + tombol OK / Cancel.
 */
public class FormTambahPenghuni extends JDialog {

    private final PenghuniController penghuniController = new PenghuniController();
    private final KamarController kamarController = new KamarController();

    private JTextField txtNama;
    private JTextField txtNoWa;
    private JTextField txtEmail;
    private JPasswordField txtPin;
    private JComboBox<Kamar> comboKamarKosong;
    private boolean berhasil = false;

    public FormTambahPenghuni(JFrame parent) {
        super(parent, "Tambah Penghuni Baru", true);
        initUI();
        isiDropdownKamarKosong();
        pack();
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

        JLabel title = new JLabel("Form Identitas Penghuni");
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(title, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtNama = new JTextField(22);
        txtNoWa = new JTextField(22);
        txtEmail = new JTextField(22);
        txtPin = new JPasswordField(22);
        comboKamarKosong = new JComboBox<>();

        int row = 0;
        addRow(formPanel, gbc, row++, "Nama Lengkap:", txtNama);
        addRow(formPanel, gbc, row++, "No. WhatsApp:", txtNoWa);
        addRow(formPanel, gbc, row++, "Email:", txtEmail);
        addRow(formPanel, gbc, row++, "PIN (min 4 digit):", txtPin);
        addRow(formPanel, gbc, row++, "Kamar Kosong:", comboKamarKosong);

        add(formPanel, BorderLayout.CENTER);

        // Tombol OK & Cancel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        JButton btnOk = new JButton("OK");
        JButton btnCancel = new JButton("Cancel");

        btnOk.addActionListener(e -> prosesSimpan());
        btnCancel.addActionListener(e -> {
            berhasil = false;
            dispose();
        });

        buttonPanel.add(btnOk);
        buttonPanel.add(btnCancel);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component field) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(field, gbc);
    }

    private void isiDropdownKamarKosong() {
        comboKamarKosong.removeAllItems();
        List<Kamar> kosong = kamarController.ambilKamarKosong();
        if (kosong.isEmpty()) {
            comboKamarKosong.addItem(null);
            comboKamarKosong.setEnabled(false);
        } else {
            for (Kamar k : kosong) {
                comboKamarKosong.addItem(k); // toString() menampilkan nomor + tipe
            }
            comboKamarKosong.setEnabled(true);
        }
    }

    private void prosesSimpan() {
        try {
            String nama = txtNama.getText().trim();
            String noWa = txtNoWa.getText().trim();
            String email = txtEmail.getText().trim();
            String pin = new String(txtPin.getPassword()).trim();
            Kamar selected = (Kamar) comboKamarKosong.getSelectedItem();

            if (selected == null) {
                throw new IllegalArgumentException("Tidak ada kamar kosong tersedia. Tambah kamar terlebih dahulu.");
            }

            String nomorKamar = selected.getNomorKamar();
            penghuniController.tambahPenghuni(nama, noWa, email, pin, nomorKamar);

            berhasil = true;
            JOptionPane.showMessageDialog(this,
                    "Penghuni \"" + nama + "\" berhasil ditambahkan ke kamar " + nomorKamar + ".",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input tidak valid",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isBerhasil() {
        return berhasil;
    }
}
