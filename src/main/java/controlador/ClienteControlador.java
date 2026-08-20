/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelo.Cliente;
import vista.ClienteVista;

/**
 *
 * @author sebaa
 */
public class ClienteControlador {
    //Referencia a modelo y vista
    private Cliente cmodelo;
    private ClienteVista cvista;
    
    //Constructores
    public ClienteControlador() {
    }

    public ClienteControlador(Cliente cmodelo, ClienteVista cvista) {
        this.cmodelo = cmodelo;
        this.cvista = cvista;
    }
    
    //Obtener prodcutos
    public void cargarDatosTabla(){
        cvista.getjTableClientes().getRowCount();
        int cont = 1;
        ArrayList<String[]> lProductos = cmodelo.obtenerClientes();
        for (String[] puntero : lProductos) {
            Object[] fila = {cont, puntero[1], puntero[2], puntero[3], puntero[4], puntero[5],puntero[6]};
            cvista.getModelo().addRow(fila);
            
        }
    }
    
    //Recuperar los datos
    public void recuperarClientes() {
        String nombre = cvista.getTxtNombre();
        String email = cvista.getTxtEmail();
        String telefono = cvista.getTxtTelefono();
        String cedula = cvista.getCedula();
        String direccion = cvista.getTxtDireccion();

        if (!nombre.isEmpty() && !email.isEmpty() && !telefono.isEmpty() && !direccion.isEmpty()) {
            cmodelo.setNombre(nombre);
            cmodelo.setCedula(cedula);
            cmodelo.setDireccion(direccion);
            cmodelo.setEmail(email);
            cmodelo.setTelefono(telefono);
            cmodelo.insertarClientes();

        }
    }
    
    
    
   
    

    public void iniciar() {
        cvista.getBtnCrear().addActionListener(e -> recuperarClientes());
        cvista.setVisible(true);
        this.cargarDatosTabla();
    }
}
