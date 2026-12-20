package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.KamarController;
import id.ac.polinema.sitemankos.controller.PenghuniController;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.Pemilik;
import id.ac.polinema.sitemankos.model.Penghuni;
import id.ac.polinema.sitemankos.model.StatusKamar;
import id.ac.polinema.sitemankos.repository.KamarRepository;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * JFrame Manajemen Kamar (sesuai Jobsheet Pertemuan 13 & 14).
 */
public class ManajemenKamar extends javax.swing.JFrame {

    private final KamarController controller = new KamarController();
    private final PenghuniController penghuniController = new PenghuniController();
    private final DefaultListModel<String> logModel = new DefaultListModel<>();
    private List<Kamar> daftarData = new ArrayList<>();
    private Pemilik pemilik;

    public ManajemenKamar() {
        this(null);
    }

    public ManajemenKamar(Pemilik pemilik) {
        this.pemilik = pemilik;
        initComponents();
        configureWindow();
        configureTable();
        configureChoices();
        tampilkanDataKeTabel();
        configureSelectionListener();
        tambahLogAktivitas("Data kamar dimuat dari PostgreSQL");
    }

    private void configureWindow() {
        setTitle("SITEMAN-KOS | Manajemen Kamar");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        if (pemilik != null) {
            lblRole.setText("Pemilik: " + pemilik.getNama());
        }
        tambahButton.setMnemonic('T');
        tambahButton.setToolTipText("Buka form tambah kamar (JFrame)");
        refreshButton.setMnemonic('R');
        refreshButton.setToolTipText("Muat ulang daftar kamar");
        ubahHargaButton.setEnabled(false);
        hapusButton.setEnabled(false);
        aktivitasList.setModel(logModel);
    }

    private void configureTable() {
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"ID", "Nomor Kamar", "Status", "Harga/Bulan", "Nama Penghuni"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        kamarTable.setModel(model);
        kamarTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void configureChoices() {
        filterStatusCombo.setSelectedIndex(0);
        kosongSajaCheck.setSelected(false);
    }

    private void configureSelectionListener() {
        kamarTable.getSelectionModel().addListSelectionListener(evt -> {
            boolean rowSelected = kamarTable.getSelectedRow() >= 0;
            ubahHargaButton.setEnabled(rowSelected);
            hapusButton.setEnabled(rowSelected);
        });
    }

    public void tambahLogAktivitas(String pesan) {
        logModel.addElement(pesan);
    }

    public void tampilkanDataKeTabel() {
        DefaultTableModel model = (DefaultTableModel) kamarTable.getModel();
        model.setRowCount(0);

        List<Kamar> semua = controller.ambilSemuaKamar();
        String filterStatus = (String) filterStatusCombo.getSelectedItem();
        boolean hanyaKosong = kosongSajaCheck.isSelected();

        daftarData = new ArrayList<>();
        for (Kamar k : semua) {
            if (hanyaKosong && k.getStatus() != StatusKamar.KOSONG) {
                continue;
            }
            if (filterStatus != null && !"Semua".equalsIgnoreCase(filterStatus)
                    && !k.getStatus().getLabel().equalsIgnoreCase(filterStatus)) {
                continue;
            }

            daftarData.add(k);
            String namaPenghuni = "";
            if (k.getStatus() == StatusKamar.TERISI) {
                Penghuni p = penghuniController.ambilPenghuniByNomorKamar(k.getNomorKamar());
                if (p != null) {
                    namaPenghuni = p.getNama();
                }
            }

            model.addRow(new Object[]{
                k.getId(),
                k.getNomorKamar(),
                k.getStatus().getLabel(),
                String.format("Rp %,.0f", k.getHargaBulanan()),
                namaPenghuni
            });
        }
    }

    private Kamar getSelectedKamar() {
        int row = kamarTable.getSelectedRow();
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
        filterPanel = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        filterStatusCombo = new javax.swing.JComboBox<>();
        kosongSajaCheck = new javax.swing.JCheckBox();
        kamarScrollPane = new javax.swing.JScrollPane();
        kamarTable = new javax.swing.JTable();
        buttonsPanel = new javax.swing.JPanel();
        tambahButton = new javax.swing.JButton();
        ubahHargaButton = new javax.swing.JButton();
        hapusButton = new javax.swing.JButton();
        refreshButton = new javax.swing.JButton();
        lblLog = new javax.swing.JLabel();
        aktivitasScrollPane = new javax.swing.JScrollPane();
        aktivitasList = new javax.swing.JList<>();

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
        lblMenu.setText("Manajemen Kamar");

        filterPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 2));

        lblFilter.setText("Filter Status:");
        filterPanel.add(lblFilter);

        filterStatusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Semua", "Kosong", "Terisi", "Maintenance" }));
        filterStatusCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                filterStatusComboActionPerformed(evt);
            }
        });
        filterPanel.add(filterStatusCombo);

        kosongSajaCheck.setText("Hanya Kamar Kosong");
        kosongSajaCheck.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kosongSajaCheckActionPerformed(evt);
            }
        });
        filterPanel.add(kosongSajaCheck);

        kamarTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nomor Kamar", "Status", "Harga/Bulan", "Nama Penghuni"
            }
        ));
        kamarScrollPane.setViewportView(kamarTable);

        buttonsPanel.setLayout(new java.awt.GridLayout(1, 4, 8, 0));

        tambahButton.setText("Tambah Kamar...");
        tambahButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tambahButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(tambahButton);

        ubahHargaButton.setText("Ubah Harga...");
        ubahHargaButton.setEnabled(false);
        ubahHargaButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ubahHargaButtonActionPerformed(evt);
            }
        });
        buttonsPanel.add(ubahHargaButton);

        hapusButton.setText("Hapus Kamar");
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

        lblLog.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLog.setText("Log Aktivitas Kamar:");

        aktivitasScrollPane.setViewportView(aktivitasList);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(kamarScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 690, Short.MAX_VALUE)
                    .addComponent(buttonsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(aktivitasScrollPane)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblRole, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblHeader)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(kembaliButton))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMenu)
                            .addComponent(filterPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblLog))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(filterPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(kamarScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(buttonsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblLog)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(aktivitasScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void kembaliButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kembaliButtonActionPerformed
        new DashboardPemilik(pemilik).setVisible(true);
        dispose();
    }//GEN-LAST:event_kembaliButtonActionPerformed

    private void tambahButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tambahButtonActionPerformed
        new FormTambahKamar(this).setVisible(true);
    }//GEN-LAST:event_tambahButtonActionPerformed

    private void ubahHargaButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ubahHargaButtonActionPerformed
        Kamar selected = getSelectedKamar();
        if (selected == null) {
            return;
        }
        String input = JOptionPane.showInputDialog(this,
                "Harga baru per bulan untuk kamar " + selected.getNomorKamar() + ":",
                String.format("%.0f", selected.getHargaBulanan()));
        if (input == null) {
            return;
        }

        double hargaBaru;
        try {
            hargaBaru = Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (hargaBaru <= 0) {
            JOptionPane.showMessageDialog(this, "Harga harus lebih dari 0.",
                    "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            return;
        }

        selected.setHargaBulanan(hargaBaru);
        KamarRepository.getInstance().editKamar(selected);
        tampilkanDataKeTabel();
        tambahLogAktivitas("Ubah harga kamar " + selected.getNomorKamar() + " -> Rp " + String.format("%,.0f", hargaBaru));
    }//GEN-LAST:event_ubahHargaButtonActionPerformed

    private void hapusButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hapusButtonActionPerformed
        Kamar selected = getSelectedKamar();
        if (selected == null) {
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Hapus kamar " + selected.getNomorKamar() + "?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                controller.hapusKamar(selected.getId());
                tampilkanDataKeTabel();
                tambahLogAktivitas("Hapus kamar " + selected.getNomorKamar());
                JOptionPane.showMessageDialog(this, "Kamar berhasil dihapus.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Gagal Menghapus", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_hapusButtonActionPerformed

    private void refreshButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refreshButtonActionPerformed
        tampilkanDataKeTabel();
        tambahLogAktivitas("Refresh daftar kamar");
    }//GEN-LAST:event_refreshButtonActionPerformed

    private void filterStatusComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filterStatusComboActionPerformed
        tampilkanDataKeTabel();
    }//GEN-LAST:event_filterStatusComboActionPerformed

    private void kosongSajaCheckActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kosongSajaCheckActionPerformed
        tampilkanDataKeTabel();
    }//GEN-LAST:event_kosongSajaCheckActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ManajemenKamar().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JList<String> aktivitasList;
    private javax.swing.JScrollPane aktivitasScrollPane;
    private javax.swing.JPanel buttonsPanel;
    private javax.swing.JPanel filterPanel;
    private javax.swing.JComboBox<String> filterStatusCombo;
    private javax.swing.JButton hapusButton;
    private javax.swing.JScrollPane kamarScrollPane;
    private javax.swing.JTable kamarTable;
    private javax.swing.JButton kembaliButton;
    private javax.swing.JCheckBox kosongSajaCheck;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblLog;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JLabel lblRole;
    private javax.swing.JButton refreshButton;
    private javax.swing.JButton tambahButton;
    private javax.swing.JButton ubahHargaButton;
    // End of variables declaration//GEN-END:variables
}
