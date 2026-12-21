package id.ac.polinema.sitemankos.UI.pemilik;

/**
 * JFrame Form Kamar (NetBeans Matisse).
 */
public class LayoutByCodeKamarFrame extends javax.swing.JFrame {

    public LayoutByCodeKamarFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kamarPanel = new javax.swing.JPanel();
        lblNomor = new javax.swing.JLabel();
        nomorField = new javax.swing.JTextField();
        lblHarga = new javax.swing.JLabel();
        hargaField = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kamar");
        setResizable(false);

        kamarPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Kamar"));
        kamarPanel.setLayout(new java.awt.GridLayout(2, 2, 6, 6));

        lblNomor.setText("Nomor Kamar:");
        kamarPanel.add(lblNomor);

        nomorField.setColumns(10);
        kamarPanel.add(nomorField);

        lblHarga.setText("Harga/Bulan:");
        kamarPanel.add(lblHarga);

        hargaField.setColumns(10);
        kamarPanel.add(hargaField);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(kamarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(kamarPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new LayoutByCodeKamarFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField hargaField;
    private javax.swing.JPanel kamarPanel;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblNomor;
    private javax.swing.JTextField nomorField;
    // End of variables declaration//GEN-END:variables
}
