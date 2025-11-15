/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package sw2.front1;

import sw2.gui.usuario.frmPrincipal;



/**
 *
 * @author brahy
 */
public class Front1 {

    public static void main(String[] args) {
        try {
            frmPrincipal f = new frmPrincipal();
            f.setVisible(true);
        } catch (Exception e) {
            System.out.println(e);
        }

    }
}
