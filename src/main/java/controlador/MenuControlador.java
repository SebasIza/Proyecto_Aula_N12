/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.Menu;
import vista.ClienteVista;
import vista.DestinoVista;
import vista.MenuVista;

/**
 *
 * @author sebaa
 */
public class MenuControlador {
    private MenuVista vista;

    public MenuControlador() {
    }

    public MenuControlador(MenuVista vista) {
        this.vista = vista;
    }
    
    public void verGestionClientes(){
        ClienteVista gc = new ClienteVista();
        gc.setVisible(true);
        this.vista.dispose();
    }
    
    public void verGestionDestinos(){
        DestinoVista dc = new DestinoVista();
        dc.setVisible(true);
        this.vista.dispose();
    }
    
    public void iniciar(){
        vista.getBtnGestionDestinos().addActionListener(e->verGestionDestinos());
        vista.setVisible(true);
    }
}
