/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.sitemankos.util;

public class TextWrap extends javax.swing.JTextArea implements javax.swing.table.TableCellRenderer{
    public TextWrap() {
        setLineWrap(true);
        setWrapStyleWord(true);
        setOpaque(true);
    }

    @Override
    public java.awt.Component getTableCellRendererComponent(
            javax.swing.JTable table, Object value, boolean isSelected,
            boolean hasFocus, int row, int column) {

            setText(value == null ? "" : value.toString());
            setFont(table.getFont());
            setBorder(javax.swing.BorderFactory.createEmptyBorder(4, 6, 4, 6));
            int lebarKolom = table.getColumnModel().getColumn(column).getWidth();
            setSize(lebarKolom, Short.MAX_VALUE);

            int tinggiIdeal = getPreferredSize().height;

        if (table.getRowHeight(row) < tinggiIdeal) {
            table.setRowHeight(row, tinggiIdeal);
        }

        if (isSelected) {
            setBackground(table.getSelectionBackground());
            setForeground(table.getSelectionForeground());
        } else {
            setBackground(table.getBackground());
            setForeground(table.getForeground());
        }
        return this;
    }
}
