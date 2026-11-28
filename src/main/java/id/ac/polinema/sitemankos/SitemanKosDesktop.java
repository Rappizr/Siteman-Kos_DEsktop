/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package id.ac.polinema.sitemankos;

/**
 *
 * @author mukha
 */
import id.ac.polinema.sitemankos.view.LoginForm;
import javax.swing.SwingUtilities;

public class SitemanKosDesktop {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}