package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.KamarController;
import id.ac.polinema.sitemankos.controller.PenghuniController;
import id.ac.polinema.sitemankos.model.Kamar;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * JFrame untuk menambah penghuni baru (menggunakan JFrame sesuai permintaan dan Jobsheet 13 & 14).
 */
public class FormTambahPenghuni extends javax.swing.JFrame {

    private final PenghuniController penghuniController = new PenghuniController();
    private final KamarController kamarController = new KamarController();
    private final ManajemenPenghuni parentFrame;

    public FormTambahPenghuni() {
        this(null);
    }

    public FormTambahPenghuni(ManajemenPenghuni parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        configureWindow();
        configureInputs();
        isiDropdownKamarKosong();
    }

    private void configureWindow() {
        setTitle("SITEMAN-KOS | Tambah Penghuni Baru");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(parentFrame);
    }

    private void configureInputs() {
        namaField.setToolTipText("Nama lengkap penghuni");
        noWaField.setToolTipText("Nomor WhatsApp aktif");
        emailField.setToolTipText("Alamat email aktif");
        pinField.setEchoChar('*');
        pinField.setToolTipText("PIN minimal 4 karakter");
        catatanArea.setLineWrap(true);
        catatanArea.setWrapStyleWord(true);
        saveButton.setMnemonic('S');
        saveButton.setToolTipText("Simpan penghuni dan tempati kamar terpilih");
        resultLabel.setText(" ");
    }

    private void isiDropdownKamarKosong() {
        kamarCombo.removeAllItems();
        List<Kamar> kosong = kamarController.ambilKamarKosong();
        if (kosong.isEmpty()) {
            kamarCombo.addItem(null);
            kamarCombo.setEnabled(false);
        } else {
            for (Kamar k : kosong) {
                kamarCombo.addItem(k);
            }
            kamarCombo.setEnabled(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        lblNama = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        lblNoWa = new javax.swing.JLabel();
        noWaField = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        lblPin = new javax.swing.JLabel();
        pinField = new javax.swing.JPasswordField();
        lblKamar = new javax.swing.JLabel();
        kamarCombo = new javax.swing.JComboBox<>();
        lblCatatan = new javax.swing.JLabel();
        catatanScrollPane = new javax.swing.JScrollPane();
        catatanArea = new javax.swing.JTextArea();
        setujuCheck = new javax.swing.JCheckBox();
        resultLabel = new javax.swing.JLabel();
        buttonsPanel = new javax.swing.JPanel();
        saveButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        titleLabel.setText("Form Identitas Penghuni");

        formPanel.setLayout(new java.awt.GridLayout(6, 2, 6, 6));

        lblNama.setText("Nama Lengkap:");
        formPanel.add(lblNama);

        namaField.setColumns(20);
        formPanel.add(namaField);

        lblNoWa.setText("No. WhatsApp:");
        formPanel.add(lblNoWa);

        noWaField.setColumns(20);
        formPanel.add(noWaField);

        lblEmail.setText("Email:");
        formPanel.add(lblEmail);

        emailField.setColumns(20);
        formPanel.add(emailField);

        lblPin.setText("PIN (min 4 digit):");
        formPanel.add(lblPin);

        pinField.setColumns(10);
        formPanel.add(pinField);

        lblKamar.setText("Kamar Kosong:");
        formPanel.add(lblKamar);
        formPanel.add(kamarCombo);

        lblCatatan.setText("Catatan:");
        formPanel.add(lblCatatan);

        catatanArea.setColumns(20);
        catatanArea.setRows(3);
        catatanScrollPane.setViewportView(catatanArea);

        formPanel.add(catatanScrollPane);

        setujuCheck.setText("Data identitas penghuni sudah benar");

        resultLabel.setText(" ");

        buttonsPanel.setLayout(new java.awt.GridLayout(1, 2, 8, 0));

        saveButton.setText("Save");
        saveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(saveButton);

        cancelButton.setText("Cancel");
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(cancelButton);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titleLabel)
                    .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(setujuCheck)
                    .addComponent(resultLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(buttonsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(titleLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(setujuCheck)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(resultLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(buttonsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void saveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveButtonActionPerformed
        String nama = namaField.getText().trim();
        String noWa = noWaField.getText().trim();
        String email = emailField.getText().trim();
        String pin = new String(pinField.getPassword()).trim();
        String catatan = catatanArea.getText().trim();
        Kamar selected = (Kamar) kamarCombo.getSelectedItem();

        if (nama.isEmpty()) {
            resultLabel.setText("Nama penghuni wajib diisi.");
            JOptionPane.showMessageDialog(this, "Nama penghuni tidak boleh kosong.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (pin.length() < 4) {
            resultLabel.setText("PIN minimal 4 karakter.");
            JOptionPane.showMessageDialog(this, "PIN minimal 4 karakter.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (selected == null) {
            resultLabel.setText("Tidak ada kamar kosong tersedia.");
            JOptionPane.showMessageDialog(this, "Tidak ada kamar kosong tersedia. Tambah kamar terlebih dahulu.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!setujuCheck.isSelected()) {
            resultLabel.setText("Centang verifikasi data terlebih dahulu.");
            JOptionPane.showMessageDialog(this, "Harap centang konfirmasi data identitas penghuni.",
                    "Konfirmasi Diperlukan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Simpan penghuni \"" + nama + "\" ke kamar " + selected.getNomorKamar() + "?",
                "Konfirmasi Simpan", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            String nomorKamar = selected.getNomorKamar();
            penghuniController.tambahPenghuni(nama, noWa, email, pin, nomorKamar);
            resultLabel.setText("Tersimpan: " + nama + " (" + pin.length() + " PIN digits)"
                    + (catatan.isEmpty() ? "" : " - " + catatan));
            if (parentFrame != null) {
                parentFrame.tampilkanDataKeTabel();
            }
            JOptionPane.showMessageDialog(this,
                    "Penghuni \"" + nama + "\" berhasil ditambahkan ke kamar " + nomorKamar + ".",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_saveButtonActionPerformed

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        dispose();
    }//GEN-LAST:event_cancelButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormTambahPenghuni().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel buttonsPanel;
    private javax.swing.JButton cancelButton;
    private javax.swing.JTextArea catatanArea;
    private javax.swing.JScrollPane catatanScrollPane;
    private javax.swing.JTextField emailField;
    private javax.swing.JPanel formPanel;
    private javax.swing.JComboBox<Kamar> kamarCombo;
    private javax.swing.JLabel lblCatatan;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblKamar;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNoWa;
    private javax.swing.JLabel lblPin;
    private javax.swing.JTextField namaField;
    private javax.swing.JTextField noWaField;
    private javax.swing.JPasswordField pinField;
    private javax.swing.JLabel resultLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JCheckBox setujuCheck;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
