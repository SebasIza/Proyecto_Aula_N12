/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelo.Cotizacion;
import vista.CotizacionVista;

/**
 *
 * @author sebaa
 */
public class CotizacionControlador {
    private CotizacionVista cvista;
    private Cotizacion cmodelo;
    private ArrayList<String[]> lClientes;
    
    // Constructores
    public CotizacionControlador() {
    }

    public CotizacionControlador(Cotizacion cmodelo, CotizacionVista cvista) {
        this.cmodelo = cmodelo;
        this.cvista = cvista;
    }
    
    // Cargar nombres de clientes en el JComboBox
    public void cargarClientesCombo() {
        cvista.getCmbClientes().removeAllItems();
        lClientes = cmodelo.obtenerClientes();

        for (String[] puntero : lClientes) {
            cvista.getCmbClientes().addItem(puntero[1]); // puntero[1] es Nombre
        }
    }

    // Autocompletar datos del cliente seleccionado
    public void autocompletarCliente() {
        int pos = cvista.getCmbClientes().getSelectedIndex();

        if (pos >= 0 && lClientes != null && pos < lClientes.size()) {
            String[] cliente = lClientes.get(pos);

            // Setea los datos en las cajas de texto de la vista
            cvista.setTxtCorreo(cliente[2]);
            cvista.setTxtTelefono(cliente[3]);
            cvista.setTxtCedula(cliente[4]);
            cvista.setTxtDireccion(cliente[5]);
        }
    }

    // Método iniciar (Misma estructura que en tu ClienteControlador)
    public void iniciar() {
        cvista.getCmbClientes().addActionListener(e -> autocompletarCliente());
        
        cvista.setVisible(true);
        this.cargarClientesCombo();
    }
}
