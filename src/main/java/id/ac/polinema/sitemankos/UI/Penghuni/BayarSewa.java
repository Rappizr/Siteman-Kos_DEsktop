/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package id.ac.polinema.sitemankos.UI.Penghuni;

import id.ac.polinema.sitemankos.controller.BayarSewaController;
import id.ac.polinema.sitemankos.model.Penghuni;
import javax.swing.JOptionPane;

public class BayarSewa extends javax.swing.JFrame {
    private Penghuni penghuni;
    private final BayarSewaController controller = new BayarSewaController();
    private long hargaSewa = 0;
    private String infoRekening = "";
    
    public BayarSewa() {
        initComponents();
        instructionArea.setLineWrap(true);
        instructionArea.setWrapStyleWord(true);
        instructionArea.setEditable(false);
        setLocationRelativeTo(null);
        setTitle("SITEMAN-KOS - Bayar Sewa");

        RekPemilikField.setEditable(false);
        bayarField.setEditable(true);
        this.infoRekening = controller.infoRekening();

        transferRadio.setSelected(true);
        tampilInfoTransfer();

        transferRadio.addActionListener(evt -> tampilInfoTransfer());
        tunaiRadio.addActionListener(evt -> tampilInfoTunai());
    }
    
    public BayarSewa(Penghuni penghuni) {
        this();
        this.penghuni = penghuni;

        if (penghuni != null) {
            lblRole.setText(" Penghuni - " + penghuni.getNama() + " ");
            this.infoRekening = controller.infoRekening();

            boolean punyaTagihan = false;
            try {
                punyaTagihan = new id.ac.polinema.sitemankos.repository.TagihanRepository()
                        .adaTagihanAktif(penghuni.getNoKamar());
            } catch (java.sql.SQLException e) {
                System.err.println("Gagal cek tagihan aktif: " + e.getMessage());
            }

            if (punyaTagihan) {
                this.hargaSewa = controller.getHargaKamar(penghuni.getNoKamar());
                transferRadio.setSelected(true);
                tampilInfoTransfer();
            } else {
                this.hargaSewa = 0;
                transferRadio.setSelected(true);
                tampilInfoTransfer();
                bayarField.setText("");
                bayarField.setEditable(false);
                transferRadio.setEnabled(false);
                tunaiRadio.setEnabled(false);
                sendButton.setEnabled(false);
                sendButton.setText("Tidak Ada Tagihan");
            }
        }
    }
    
    private String formatRupiah(long nominal) {
        return "Rp " + String.format("%,d", nominal).replace(',', '.');
    }

    private void tampilInfoTransfer() {
        lblRekPemilik.setVisible(true);
        RekPemilikField.setVisible(true);
        lblNominal.setVisible(true);
        bayarField.setVisible(true);

        instructionPane.setVisible(false);

        lblRekPemilik.setText("Transfer ke Rekening Pemilik");
        RekPemilikField.setText(this.infoRekening);
        lblNominal.setText("Nominal Bayar (Rp)");
        bayarField.setText(this.hargaSewa > 0 ? String.format("%,d", this.hargaSewa).replace(',', '.') : "");
    }
    
    private void tampilInfoTunai() {
        lblRekPemilik.setVisible(false);
        RekPemilikField.setVisible(false);
        lblNominal.setVisible(false);
        bayarField.setVisible(false);

        instructionPane.setVisible(true);

        String formatHarga = "Rp " + String.format("%,d", this.hargaSewa).replace(',', '.');
        instructionArea.setText("Silakan berikan uang sewa sebesar " + formatHarga + " langsung ke pemilik kos.\n\n" 
                + "Setelah itu, klik tombol Kirim untuk menunggu verifikasi pemilik."
        );
    }
    
    private void tampilHasilBayar(String hasil) {
        if ("OK".equals(hasil)) {
            JOptionPane.showMessageDialog(this,
                    "Pembayaran berhasil dikirim! Status: PENDING (menunggu verifikasi pemilik).",
                    "Sukses", JOptionPane.INFORMATION_MESSAGE);
            new KamarTagihan(this.penghuni).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, hasil, "Peringatan", 
                    JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void prosesKirimPembayaran() {
       if (!validasiInput()) return;

        String nominalBersih = transferRadio.isSelected()
                ? bayarField.getText().replaceAll("[^0-9]", "")
                : String.valueOf(this.hargaSewa);

        String hasil = controller.kirimPembayaran(
                this.penghuni.getNama(),
                this.penghuni.getNoKamar(),
                nominalBersih
        );

        tampilHasilBayar(hasil);
    }
    
    private boolean validasiInput() {
        if (this.penghuni == null) {
            JOptionPane.showMessageDialog(this, "Data penghuni tidak ditemukan!");
            return false;
        }
        // Validasi nominal kosong hanya dicek saat Transfer dipilih
        if (transferRadio.isSelected() && bayarField.getText().replaceAll("[^0-9]", "").isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nominal bayar wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void resetForm() {
        transferRadio.setSelected(true);
        tampilInfoTransfer();
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        lblRole = new javax.swing.JLabel();
        lblHeader = new javax.swing.JLabel();
        buttonBack = new javax.swing.JButton();
        lblJudul = new javax.swing.JLabel();
        bayarField = new javax.swing.JTextField();
        lblNominal = new javax.swing.JLabel();
        transferRadio = new javax.swing.JRadioButton();
        tunaiRadio = new javax.swing.JRadioButton();
        lblRekPemilik = new javax.swing.JLabel();
        RekPemilikField = new javax.swing.JTextField();
        cancelButton = new javax.swing.JButton();
        sendButton = new javax.swing.JButton();
        instructionPane = new javax.swing.JScrollPane();
        instructionArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblRole.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRole.setText("Penghuni");
        lblRole.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setText("SITEMAN - KOS");

        buttonBack.setText("Kembali");
        buttonBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonBackActionPerformed(evt);
            }
        });

        lblJudul.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblJudul.setText("Bayar Sewa");

        lblNominal.setText("Nominal Bayar (Rp)");

        buttonGroup1.add(transferRadio);
        transferRadio.setText("Transfer");

        buttonGroup1.add(tunaiRadio);
        tunaiRadio.setText("Tunai");

        lblRekPemilik.setText("Transfer ke Rekening Pemilik");

        RekPemilikField.setText("BCA 12345678 a.n Suroto");

        cancelButton.setText("Batal");
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });

        sendButton.setText("Kirim");
        sendButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sendButtonActionPerformed(evt);
            }
        });

        instructionArea.setColumns(20);
        instructionArea.setRows(5);
        instructionPane.setViewportView(instructionArea);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(RekPemilikField, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRekPemilik)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblRole, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(buttonBack))
                    .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(transferRadio, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tunaiRadio, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblNominal)
                    .addComponent(bayarField, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(instructionPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cancelButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(sendButton)))
                .addContainerGap(7, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHeader)
                    .addComponent(lblRole)
                    .addComponent(buttonBack))
                .addGap(13, 13, 13)
                .addComponent(lblJudul)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(transferRadio)
                    .addComponent(tunaiRadio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRekPemilik)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(RekPemilikField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addComponent(lblNominal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(bayarField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(instructionPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cancelButton)
                    .addComponent(sendButton))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttonBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonBackActionPerformed
        // TODO add your handling code here:
        new DashboardPenghuni(this.penghuni).setVisible(true);
        dispose();
    }//GEN-LAST:event_buttonBackActionPerformed

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        // TODO add your handling code here:
        new KamarTagihan(this.penghuni).setVisible(true);
        dispose();
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void sendButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sendButtonActionPerformed
        // TODO add your handling code here:
        prosesKirimPembayaran();
    }//GEN-LAST:event_sendButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(BayarSewa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BayarSewa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BayarSewa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BayarSewa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BayarSewa().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField RekPemilikField;
    private javax.swing.JTextField bayarField;
    private javax.swing.JButton buttonBack;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton cancelButton;
    private javax.swing.JTextArea instructionArea;
    private javax.swing.JScrollPane instructionPane;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblNominal;
    private javax.swing.JLabel lblRekPemilik;
    private javax.swing.JLabel lblRole;
    private javax.swing.JButton sendButton;
    private javax.swing.JRadioButton transferRadio;
    private javax.swing.JRadioButton tunaiRadio;
    // End of variables declaration//GEN-END:variables
}
