package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.PenghuniController;
import id.ac.polinema.sitemankos.model.Pemilik;
import id.ac.polinema.sitemankos.model.Penghuni;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * JFrame Manajemen Penghuni (sesuai Jobsheet Pertemuan 13 & 14).
 */
public class ManajemenPenghuni extends javax.swing.JFrame {

    private final PenghuniController controller = new PenghuniController();
    private List<Penghuni> daftarData = new ArrayList<>();
    private Pemilik pemilik;

    public ManajemenPenghuni() {
        this(null);
    }

    public ManajemenPenghuni(Pemilik pemilik) {
        this.pemilik = pemilik;
        initComponents();
        configureWindow();
        configureTable();
        tampilkanDataKeTabel();
        configureSelectionListener();
    }

    private void configureWindow() {
        setTitle("SITEMAN-KOS | Manajemen Penghuni");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        if (pemilik != null) {
            lblRole.setText("Pemilik: " + pemilik.getNama());
        }
        tambahButton.setMnemonic('T');
        tambahButton.setToolTipText("Buka form tambah penghuni (JFrame)");
        refreshButton.setMnemonic('R');
        refreshButton.setToolTipText("Muat ulang daftar penghuni");
        detailButton.setEnabled(false);
        hapusButton.setEnabled(false);
    }

    private void configureTable() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Nama", "No. WA", "Email", "No. Kamar"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        penghuniTable.setModel(model);
        penghuniTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void configureSelectionListener() {
        penghuniTable.getSelectionModel().addListSelectionListener(evt -> {
            boolean rowSelected = penghuniTable.getSelectedRow() >= 0;
            detailButton.setEnabled(rowSelected);
            hapusButton.setEnabled(rowSelected);
        });
    }

    public void tampilkanDataKeTabel() {
        DefaultTableModel model = (DefaultTableModel) penghuniTable.getModel();
        model.setRowCount(0);
        daftarData = controller.ambilSemuaPenghuni();
        for (Penghuni p : daftarData) {
            model.addRow(new Object[]{
                p.getId(),
                p.getNama(),
                p.getNoWa(),
                p.getEmail(),
                p.getNoKamar()
            });
        }
    }

    private Penghuni getSelectedPenghuni() {
        int row = penghuniTable.getSelectedRow();
        if (row < 0 || row >= daftarData.size()) {
            return null;
        }
        return daftarData.get(row);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblRole = new javax.swing.JLabel();
        lblHeader = new javax.swing.JLabel();
        kembaliButton = new javax.swing.JButton();
        lblMenu = new javax.swing.JLabel();
        penghuniScrollPane = new javax.swing.JScrollPane();
        penghuniTable = new javax.swing.JTable();
        buttonsPanel = new javax.swing.JPanel();
        tambahButton = new javax.swing.JButton();
        detailButton = new javax.swing.JButton();
        hapusButton = new javax.swing.JButton();
        refreshButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblRole.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRole.setText(" Pemilik");
        lblRole.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblHeader.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHeader.setText("SITEMAN - KOS");

        kembaliButton.setText("Kembali");
        kembaliButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kembaliButtonActionPerformed(evt);
            }
        });

        lblMenu.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblMenu.setText("Manajemen Penghuni");

        penghuniTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama", "No. WA", "Email", "No. Kamar"
            }
        ));
        penghuniScrollPane.setViewportView(penghuniTable);

        buttonsPanel.setLayout(new java.awt.GridLayout(1, 4, 8, 0));

        tambahButton.setText("Tambah Penghuni...");
        tambahButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tambahButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(tambahButton);

        detailButton.setText("Detail");
        detailButton.setEnabled(false);
        detailButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                detailButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(detailButton);

        hapusButton.setText("Hapus Penghuni");
        hapusButton.setEnabled(false);
        hapusButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hapusButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(hapusButton);

        refreshButton.setText("Refresh");
        refreshButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refreshButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(refreshButton);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(penghuniScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 670, Short.MAX_VALUE)
                    .addComponent(buttonsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblRole, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblHeader)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(kembaliButton))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblMenu)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(14, 14, 14))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRole)
                    .addComponent(lblHeader)
                    .addComponent(kembaliButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblMenu)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(penghuniScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(buttonsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kembaliButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kembaliButtonActionPerformed
        new DashboardPemilik(pemilik).setVisible(true);
        dispose();
    }//GEN-LAST:event_kembaliButtonActionPerformed

    private void tambahButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tambahButtonActionPerformed
        new FormTambahPenghuni(this).setVisible(true);
    }//GEN-LAST:event_tambahButtonActionPerformed

    private void detailButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_detailButtonActionPerformed
        Penghuni selected = getSelectedPenghuni();
        if (selected == null) {
            return;
        }
        String info = "ID: " + selected.getId()
                + "\nNama: " + selected.getNama()
                + "\nNo. WA: " + selected.getNoWa()
                + "\nEmail: " + selected.getEmail()
                + "\nKamar: " + selected.getNoKamar();
        JOptionPane.showMessageDialog(this, info, "Detail Penghuni", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_detailButtonActionPerformed

    private void hapusButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hapusButtonActionPerformed
        Penghuni selected = getSelectedPenghuni();
        if (selected == null) {
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Hapus penghuni \"" + selected.getNama() + "\" (kamar " + selected.getNoKamar() + ")?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                controller.hapusPenghuni(selected.getId());
                tampilkanDataKeTabel();
                JOptionPane.showMessageDialog(this, "Penghuni berhasil dihapus. Kamar dikosongkan.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_hapusButtonActionPerformed

    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
        tampilkanDataKeTabel();
    }//GEN-LAST:event_refreshButtonActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ManajemenPenghuni().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel buttonsPanel;
    private javax.swing.JButton detailButton;
    private javax.swing.JButton hapusButton;
    private javax.swing.JButton kembaliButton;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JLabel lblRole;
    private javax.swing.JScrollPane penghuniScrollPane;
    private javax.swing.JTable penghuniTable;
    private javax.swing.JButton refreshButton;
    private javax.swing.JButton tambahButton;
    // End of variables declaration//GEN-END:variables
}
