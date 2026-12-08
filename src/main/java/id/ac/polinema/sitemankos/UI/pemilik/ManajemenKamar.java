package id.ac.polinema.sitemankos.UI.pemilik;

import id.ac.polinema.sitemankos.controller.KamarController;
import id.ac.polinema.sitemankos.controller.PenghuniController;
import id.ac.polinema.sitemankos.model.Kamar;
import id.ac.polinema.sitemankos.model.Pemilik;
import id.ac.polinema.sitemankos.model.Penghuni;
import id.ac.polinema.sitemankos.model.StatusKamar;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * UI Manajemen Kamar - menampilkan daftar kamar, tambah, hapus.
 * Ketika kamar ditambah, langsung muncul di tabel (desktop UI).
 */
public class ManajemenKamar extends JFrame {

    private final KamarController controller = new KamarController();
    private final PenghuniController penghuniController = new PenghuniController();
    private DefaultTableModel modelTabel;
    private JTable tabelKamar;
    private List<Kamar> daftarData;
    private Pemilik pemilik;

    public ManajemenKamar() {
        this(null);
    }

    public ManajemenKamar(Pemilik pemilik) {
        this.pemilik = pemilik;
        initUI();
        tampilkanDataKeTabel();
    }

    private void initUI() {
        setTitle("SITEMAN-KOS | Manajemen Kamar");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(720, 480);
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

        // Menu title + tombol
        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        JLabel lblMenu = new JLabel("Manajemen Kamar");
        lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JButton btnTambah = new JButton("Tambah Kamar");
        btnTambah.addActionListener(e -> bukaFormTambahKamar());
        JButton btnHapus = new JButton("Hapus Kamar");
        btnHapus.setEnabled(false);
        btnHapus.addActionListener(e -> hapusKamarTerpilih());
        menuPanel.add(lblMenu);
        menuPanel.add(btnTambah);
        menuPanel.add(btnHapus);

        // Tabel
        modelTabel = new DefaultTableModel(
                new Object[]{"ID", "Nomor Kamar", "Status", "Harga/Bulan", "Nama Penghuni"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelKamar = new JTable(modelTabel);
        tabelKamar.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelKamar.getSelectionModel().addListSelectionListener(e -> {
            btnHapus.setEnabled(tabelKamar.getSelectedRow() >= 0);
        });
        JScrollPane scroll = new JScrollPane(tabelKamar);

        // Layout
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
        daftarData = controller.ambilSemuaKamar();
        for (Kamar k : daftarData) {
            String namaPenghuni = "";
            if (k.getStatus() == StatusKamar.TERISI) {
                Penghuni p = penghuniController.ambilPenghuniByNomorKamar(k.getNomorKamar());
                if (p != null) {
                    namaPenghuni = p.getNama();
                }
            }
            modelTabel.addRow(new Object[]{
                k.getId(),
                k.getNomorKamar(),
                k.getStatus().getLabel(),
                String.format("Rp %,.0f", k.getHargaBulanan()),
                namaPenghuni
            });
        }
    }

    private void bukaFormTambahKamar() {
        JTextField inputNomor = new JTextField(12);
        JTextField inputHarga = new JTextField(12);
        JComboBox<String> comboTipe = new JComboBox<>(new String[]{"Standar", "VIP"});

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.add(new JLabel("Nomor Kamar:"));
        form.add(inputNomor);
        form.add(new JLabel("Tipe Kamar:"));
        form.add(comboTipe);
        form.add(new JLabel("Harga Bulanan (Rp):"));
        form.add(inputHarga);

        Object[] tombol = {"Simpan", "Batal"};

        while (true) {
            int pilihan = JOptionPane.showOptionDialog(
                    this, form, "Tambah Kamar Baru",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                    null, tombol, tombol[0]);

            if (pilihan != 0) break;

            try {
                String nomor = inputNomor.getText().trim();
                String tipe = (String) comboTipe.getSelectedItem();
                double harga = Double.parseDouble(inputHarga.getText().trim().replace(".", "").replace(",", ""));

                // Polymorphism via overloaded/dispatch method
                controller.tambahKamar(tipe, nomor, harga);
                tampilkanDataKeTabel(); // langsung muncul di UI
                JOptionPane.showMessageDialog(this,
                        "Kamar " + nomor.toUpperCase() + " (" + tipe + ") berhasil ditambahkan.",
                        "Sukses", JOptionPane.INFORMATION_MESSAGE);
                break;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Harga harus berupa angka.", "Input tidak valid",
                        JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Input tidak valid",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hapusKamarTerpilih() {
        int row = tabelKamar.getSelectedRow();
        if (row < 0) return;

        Kamar selected = daftarData.get(row);
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Hapus kamar " + selected.getNomorKamar() + "?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                controller.hapusKamar(selected.getId());
                tampilkanDataKeTabel();
                JOptionPane.showMessageDialog(this, "Kamar berhasil dihapus.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Gagal menghapus",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
