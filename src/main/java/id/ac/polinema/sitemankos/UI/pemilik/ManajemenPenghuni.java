package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.PenghuniController;
import id.ac.polinema.sitemankos.model.Pemilik;
import id.ac.polinema.sitemankos.model.Penghuni;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * UI Manajemen Penghuni - daftar penghuni + tombol Tambah (membuka window FormTambahPenghuni)
 */
public class ManajemenPenghuni extends JFrame {

    private final PenghuniController controller = new PenghuniController();
    private DefaultTableModel modelTabel;
    private JTable tabelPenghuni;
    private List<Penghuni> daftarData;
    private Pemilik pemilik;
    
    

    public ManajemenPenghuni() {
        this(null);
    }

    public ManajemenPenghuni(Pemilik pemilik) {
        this.pemilik = pemilik;
        initUI();
        tampilkanDataKeTabel();
    }

    private void initUI() {
        setTitle("SITEMAN-KOS | Manajemen Penghuni");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 12, 6, 12));

        JLabel lblRole = new JLabel(pemilik != null ? "Pemilik: " + pemilik.getNama() : "Pemilik");
        lblRole.setBorder(BorderFactory.createLineBorder(java.awt.Color.BLACK));
        lblRole.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JLabel lblHeader = new JLabel("SITEMAN - KOS");
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JButton btnKembali = new JButton("Kembali");
        btnKembali.addActionListener(e -> {
            new DashboardPemilik(pemilik).setVisible(true);
            dispose();
        });

        JPanel topLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        topLeft.add(lblRole);
        topLeft.add(lblHeader);

        headerPanel.add(topLeft, BorderLayout.WEST);
        headerPanel.add(btnKembali, BorderLayout.EAST);

        // Menu
        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        JLabel lblMenu = new JLabel("Manajemen Penghuni");
        lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JButton btnTambah = new JButton("Tambah Penghuni");
        btnTambah.addActionListener(e -> bukaFormTambahPenghuni());

        JButton btnHapus = new JButton("Hapus Penghuni");
        btnHapus.setEnabled(false);
        btnHapus.addActionListener(e -> hapusPenghuniTerpilih());

        menuPanel.add(lblMenu);
        menuPanel.add(btnTambah);
        menuPanel.add(btnHapus);

        // Tabel
        modelTabel = new DefaultTableModel(
                new Object[]{"ID", "Nama", "No. WA", "Email", "No. Kamar"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelPenghuni = new JTable(modelTabel);
        tabelPenghuni.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelPenghuni.getSelectionModel().addListSelectionListener(e -> {
            btnHapus.setEnabled(tabelPenghuni.getSelectedRow() >= 0);
        });
        JScrollPane scroll = new JScrollPane(tabelPenghuni);

        JPanel center = new JPanel(new BorderLayout(0, 8));
        center.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        center.add(menuPanel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);

        setLayout(new BorderLayout());
        add(headerPanel, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
    }

    private void tampilkanDataKeTabel() {
        modelTabel.setRowCount(0);
        daftarData = controller.ambilSemuaPenghuni();
        for (Penghuni p : daftarData) {
            modelTabel.addRow(new Object[]{
                p.getId(),
                p.getNama(),
                p.getNoWa(),
                p.getEmail(),
                p.getNoKamar()
            });
        }
    }

    private void bukaFormTambahPenghuni() {
        // Window baru berisi form + dropdown kamar kosong + OK/Cancel
        FormTambahPenghuni dialog = new FormTambahPenghuni(this);
        dialog.setVisible(true);
        if (dialog.isBerhasil()) {
            tampilkanDataKeTabel(); // refresh setelah sukses
        }
    }

    private void hapusPenghuniTerpilih() {
        int row = tabelPenghuni.getSelectedRow();
        if (row < 0) return;

        Penghuni selected = daftarData.get(row);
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
    }
}
