package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.KamarController;
import id.ac.polinema.sitemankos.controller.PenghuniController;
import id.ac.polinema.sitemankos.model.Kamar;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;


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
//        pinField.setEchoChar('·');
        pinField.setToolTipText("PIN harus tepat 6 digit angka");
        saveButton.setMnemonic('S');
        saveButton.setToolTipText("Simpan penghuni dan tempati kamar terpilih");
        resultLabel.setText(" ");
        ((AbstractDocument) pinField.getDocument()).setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                    throws BadLocationException {
                if (string == null) return;
                if (string.matches("\\d+") && (fb.getDocument().getLength() + string.length()) <= 6) {
                    super.insertString(fb, offset, string, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                    throws BadLocationException {
                if (text == null) return;
                if (text.matches("\\d*") && (fb.getDocument().getLength() - length + text.length()) <= 6) {
                    super.replace(fb, offset, length, text, attrs);
                }
            }
        });
    }

    private void isiDropdownKamarKosong() {
        kamarCombo.removeAllItems();
        List<Kamar> kosong = kamarController.getKamarKosong();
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
        setujuCheck = new javax.swing.JCheckBox();
        resultLabel = new javax.swing.JLabel();
        buttonsPanel = new javax.swing.JPanel();
        saveButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        titleLabel.setText("Form Identitas Penghuni");

        formPanel.setLayout(new java.awt.GridLayout(5, 2, 6, 6));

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

        lblPin.setText("PIN (6 digit):");
        formPanel.add(lblPin);

        pinField.setColumns(6);
        formPanel.add(pinField);

        lblKamar.setText("Kamar Kosong:");
        formPanel.add(lblKamar);
        formPanel.add(kamarCombo);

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
        Kamar selected = (Kamar) kamarCombo.getSelectedItem();

        if (nama.isEmpty()) {
            resultLabel.setText("Nama is required.");
            JOptionPane.showMessageDialog(this, "Nama is required.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (noWa.isEmpty()) {
            resultLabel.setText("No. WhatsApp is required.");
            JOptionPane.showMessageDialog(this, "No. WhatsApp is required.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!noWa.matches("\\d{8,15}")) {
            resultLabel.setText("No. WhatsApp must be 8-15 digits.");
            JOptionPane.showMessageDialog(this, "No. WhatsApp must be numeric (8-15 digits).",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (email.isEmpty()) {
            resultLabel.setText("Email is required.");
            JOptionPane.showMessageDialog(this, "Email is required.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!email.contains("@") || !email.contains(".")) {
            resultLabel.setText("Email is invalid.");
            JOptionPane.showMessageDialog(this, "Email format is invalid.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (pin.isEmpty()) {
            resultLabel.setText("PIN is required.");
            JOptionPane.showMessageDialog(this, "PIN is required.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!pin.matches("\\d{6}")) {
            resultLabel.setText("PIN must be 6 digits.");
            JOptionPane.showMessageDialog(this, "PIN must be exactly 6 digits (numbers only).",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (selected == null) {
            resultLabel.setText("Room is required.");
            JOptionPane.showMessageDialog(this, "No empty room available. Please add a room first.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!setujuCheck.isSelected()) {
            resultLabel.setText("Please confirm data.");
            JOptionPane.showMessageDialog(this, "Please check the confirmation box first.",
                    "Confirmation Required", JOptionPane.WARNING_MESSAGE);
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
            resultLabel.setText("Tersimpan: " + nama + " (" + pin.length() + " PIN digits)");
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
    private javax.swing.JTextField emailField;
    private javax.swing.JPanel formPanel;
    private javax.swing.JComboBox<Kamar> kamarCombo;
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
