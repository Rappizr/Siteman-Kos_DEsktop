/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package id.ac.polinema.sitemankos;

/**
 *
 * @author mukha
 */
import id.ac.polinema.sitemankos.UI.LoginForm;
import javax.swing.SwingUtilities;

public class SitemanKosDesktop {

    public static void main(String[] args) {
        javax.swing.UIManager.put("Button.defaultButtonFollowsFocus", Boolean.FALSE);
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}