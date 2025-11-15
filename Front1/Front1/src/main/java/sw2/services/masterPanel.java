/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sw2.services;

import javax.swing.JDialog;
import javax.swing.JPanel;

/**
 *
 * @author brahy
 */
public abstract class masterPanel extends JPanel{
    private  JDialog modalPadre;
    public abstract <T> T getSelection();
    public abstract void CargarTabla();
    
    public void setModalPadre(JDialog dialog){
    this.modalPadre = dialog;
    }
    
    public void ClaseModal(){
    
        if (this.modalPadre!=null) {
            this.modalPadre.dispose();
            
        }
    }
}
