package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.KamarController;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.StatusKamar;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 * JFrame untuk menambah kamar baru (sesuai Jobsheet Pertemuan 13 & 14).
 * Menggunakan JTextField, JRadioButton + ButtonGroup, JComboBox, JTextArea, JButton, dan validasi JOptionPane.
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
        tipeGroup.add(standarRadio);
        tipeGroup.add(vipRadio);
        standarRadio.setSelected(true);
        statusCombo.setSelectedIndex(0);
    }

    private void configureInputs() {
        nomorField.setToolTipText("Contoh: A04, B02");
        hargaField.setToolTipText("Masukkan harga sewa bulanan (angka tanpa titik)");
        catatanArea.setLineWrap(true);
        catatanArea.setWrapStyleWord(true);
        saveButton.setMnemonic('S');
        saveButton.setToolTipText("Simpan data kamar ke database");
        resultLabel.setText(" ");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tipeGroup = new javax.swing.ButtonGroup();
        titleLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        lblNomor = new javax.swing.JLabel();
        nomorField = new javax.swing.JTextField();
        lblTipe = new javax.swing.JLabel();
        tipePanel = new javax.swing.JPanel();
        standarRadio = new javax.swing.JRadioButton();
        vipRadio = new javax.swing.JRadioButton();
        lblHarga = new javax.swing.JLabel();
        hargaField = new javax.swing.JTextField();
        lblStatus = new javax.swing.JLabel();
        statusCombo = new javax.swing.JComboBox<>();
        lblCatatan = new javax.swing.JLabel();
        catatanScrollPane = new javax.swing.JScrollPane();
        catatanArea = new javax.swing.JTextArea();
        resultLabel = new javax.swing.JLabel();
        buttonsPanel = new javax.swing.JPanel();
        saveButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        titleLabel.setText("Form Tambah Kamar");

        formPanel.setLayout(new java.awt.GridLayout(5, 2, 6, 6));

        lblNomor.setText("Nomor Kamar:");
        formPanel.add(lblNomor);

        nomorField.setColumns(15);
        formPanel.add(nomorField);

        lblTipe.setText("Tipe Kamar:");
        formPanel.add(lblTipe);

        tipePanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 0));

        standarRadio.setText("Standar");
        tipePanel.add(standarRadio);

        vipRadio.setText("VIP");
        tipePanel.add(vipRadio);

        formPanel.add(tipePanel);

        lblHarga.setText("Harga/Bulan (Rp):");
        formPanel.add(lblHarga);

        hargaField.setColumns(15);
        formPanel.add(hargaField);

        lblStatus.setText("Status Awal:");
        formPanel.add(lblStatus);

        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kosong", "Maintenance" }));
        formPanel.add(statusCombo);

        lblCatatan.setText("Catatan:");
        formPanel.add(lblCatatan);

        catatanArea.setColumns(20);
        catatanArea.setRows(3);
        catatanScrollPane.setViewportView(catatanArea);

        formPanel.add(catatanScrollPane);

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
        String tipe = standarRadio.isSelected() ? "Standar" : "VIP";
        String statusPilihan = (String) statusCombo.getSelectedItem();
        String catatan = catatanArea.getText().trim();

        // Validasi 1: Nomor kamar wajib diisi
        if (nomor.isEmpty()) {
            resultLabel.setText("Nomor kamar wajib diisi.");
            JOptionPane.showMessageDialog(this, "Nomor kamar tidak boleh kosong.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validasi 2: Harga harus angka
        double harga;
        try {
            harga = Double.parseDouble(hargaText);
        } catch (NumberFormatException e) {
            resultLabel.setText("Harga harus berupa angka.");
            JOptionPane.showMessageDialog(this, "Harga per bulan harus berupa angka (tanpa titik/koma).",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validasi 3: Rentang nilai harga > 0
        if (harga <= 0) {
            resultLabel.setText("Harga harus lebih dari 0.");
            JOptionPane.showMessageDialog(this, "Harga per bulan harus lebih dari 0.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Simpan kamar " + nomor.toUpperCase() + " (" + tipe + ") dengan harga Rp "
                + String.format("%,.0f", harga) + "?",
                "Konfirmasi Simpan", JOptionPane.YES_NO_OPTION);
        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            controller.tambahKamar(tipe, nomor, harga);
            if ("Maintenance".equalsIgnoreCase(statusPilihan)) {
                Kamar baru = controller.ambilSemuaKamar().stream()
                        .filter(k -> k.getNomorKamar().equalsIgnoreCase(nomor))
                        .findFirst().orElse(null);
                if (baru != null) {
                    baru.setStatus(StatusKamar.MAINTENANCE);
                    id.ac.polinema.sitemankos.repository.KamarRepository.getInstance().editKamar(baru);
                }
            }
            resultLabel.setText("Tersimpan: " + nomor.toUpperCase() + " (" + tipe + ")"
                    + (catatan.isEmpty() ? "" : " - " + catatan));
            if (parentFrame != null) {
                parentFrame.tampilkanDataKeTabel();
                parentFrame.tambahLogAktivitas("Tambah kamar " + nomor.toUpperCase() + " (" + tipe + ")");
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
    private javax.swing.JTextArea catatanArea;
    private javax.swing.JScrollPane catatanScrollPane;
    private javax.swing.JPanel formPanel;
    private javax.swing.JTextField hargaField;
    private javax.swing.JLabel lblCatatan;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblNomor;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTipe;
    private javax.swing.JTextField nomorField;
    private javax.swing.JLabel resultLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JRadioButton standarRadio;
    private javax.swing.JComboBox<String> statusCombo;
    private javax.swing.ButtonGroup tipeGroup;
    private javax.swing.JPanel tipePanel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JRadioButton vipRadio;
    // End of variables declaration//GEN-END:variables
}
