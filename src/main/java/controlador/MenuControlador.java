/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.Menu;
import modelo.Cliente;
import modelo.Destino;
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

    public void verGestionClientes() {
        Cliente modelo = new Cliente();
        ClienteVista vistaClientes = new ClienteVista();
        ClienteControlador control = new ClienteControlador(modelo, vistaClientes);
        control.iniciar(); // Carga los datos de la base de datos en la tabla y activa eventos
        this.vista.dispose();// Cierra la ventana del menú principal
    }

    public void verGestionDestinos() {
        Destino modelo = new Destino();
        DestinoVista vistaDestinos = new DestinoVista();
        DestinoControlador control = new DestinoControlador(modelo, vistaDestinos);
        control.iniciar(); // Carga los datos de la base de datos en la tabla y activa eventos
        this.vista.dispose();// Cierra la ventana del menú principa
    }

    public void iniciar() {
        vista.getBtnGestionClientes().addActionListener(e -> verGestionClientes());
        vista.getBtnGestionDestinos().addActionListener(e -> verGestionDestinos());
        vista.setVisible(true);// Muestra la interfaz del menú
        vista.setLocationRelativeTo(null);// Centra la ventana en la pantalla
    }
}

