package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.KamarController;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.StatusKamar;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * JFrame untuk menambah kamar baru.
 */
public class FormTambahKamar extends javax.swing.JFrame {

    private final KamarController controller = new KamarController();
    private final ManajemenKamar parentFrame;

    public FormTambahKamar() {
        this(null);
    }

    public FormTambahKamar(ManajemenKamar parentFrame) {
        this.parentFrame = parentFrame;
        initComponents();
        configureWindow();
        configureChoices();
        configureInputs();
    }

    private void configureWindow() {
        setTitle("SITEMAN-KOS | Tambah Kamar Baru");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(parentFrame);
    }

    private void configureChoices() {
        statusCombo.setSelectedIndex(0);
    }

    private void configureInputs() {
        nomorField.setToolTipText("Contoh: A04, B02");
        hargaField.setToolTipText("Masukkan harga sewa bulanan (angka tanpa titik)");
        saveButton.setMnemonic('S');
        saveButton.setToolTipText("Simpan data kamar ke database");
        resultLabel.setText(" ");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        lblNomor = new javax.swing.JLabel();
        nomorField = new javax.swing.JTextField();
        lblHarga = new javax.swing.JLabel();
        hargaField = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        resultLabel = new javax.swing.JLabel();
        buttonsPanel = new javax.swing.JPanel();
        saveButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        titleLabel.setText("Form Tambah Kamar");

        formPanel.setLayout(new java.awt.GridLayout(3, 2, 6, 6));

        lblNomor.setText("Nomor Kamar:");
        formPanel.add(lblNomor);

        nomorField.setColumns(15);
        formPanel.add(nomorField);

        lblHarga.setText("Harga/Bulan (Rp):");
        formPanel.add(lblHarga);

        hargaField.setColumns(15);
        formPanel.add(hargaField);

        lblStatus.setText("Status Awal:");
        formPanel.add(lblStatus);

        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kosong", "Maintenance" }));
        formPanel.add(statusCombo);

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
                    .addComponent(formPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(resultLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                .addComponent(resultLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(buttonsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void saveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveButtonActionPerformed
        String nomor = nomorField.getText().trim();
        String hargaText = hargaField.getText().trim();
        String statusPilihan = (String) statusCombo.getSelectedItem();

        if (nomor.isEmpty()) {
            resultLabel.setText("Nomor kamar is required.");
            JOptionPane.showMessageDialog(this, "Nomor kamar is required.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (hargaText.isEmpty()) {
            resultLabel.setText("Harga/Bulan is required.");
            JOptionPane.showMessageDialog(this, "Harga/Bulan is required.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double harga;
        try {
            harga = Double.parseDouble(hargaText);
        } catch (NumberFormatException e) {
            resultLabel.setText("Harga must be a number.");
            JOptionPane.showMessageDialog(this, "Harga/Bulan must be a number (without dots/commas).",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (harga <= 0) {
            resultLabel.setText("Harga must be greater than 0.");
            JOptionPane.showMessageDialog(this, "Harga/Bulan must be greater than 0.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Simpan kamar " + nomor.toUpperCase() + " dengan harga Rp "
                + String.format("%,.0f", harga) + "?",
                "Konfirmasi Simpan", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            controller.addKamar(nomor, harga);
            if ("Maintenance".equalsIgnoreCase(statusPilihan)) {
                Kamar baru = controller.getSemuaKamar().stream()
                        .filter(k -> k.getNomorKamar().equalsIgnoreCase(nomor))
                        .findFirst().orElse(null);
                if (baru != null) {
                    baru.setStatus(StatusKamar.MAINTENANCE);
                    controller.editKamar(baru);
                }
            }
            resultLabel.setText("Tersimpan: " + nomor.toUpperCase());
            if (parentFrame != null) {
                parentFrame.tampilkanDataKeTabel();
                parentFrame.tambahLogAktivitas("Tambah kamar " + nomor.toUpperCase());
            }
            JOptionPane.showMessageDialog(this,
                    "Kamar " + nomor.toUpperCase() + " berhasil ditambahkan.",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (IllegalArgumentException | IllegalStateException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Gagal Menyimpan", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_saveButtonActionPerformed

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        dispose();
    }//GEN-LAST:event_cancelButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormTambahKamar().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel buttonsPanel;
    private javax.swing.JButton cancelButton;
    private javax.swing.JPanel formPanel;
    private javax.swing.JTextField hargaField;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblNomor;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JTextField nomorField;
    private javax.swing.JLabel resultLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
