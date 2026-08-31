/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import javax.swing.JOptionPane;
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

    //Obtener clientes
    public void cargarDatosTabla() {
        cvista.getModelo().setRowCount(0);
        ArrayList<String[]> lClientes = cmodelo.obtenerClientes();
        for (String[] puntero : lClientes) {
            Object[] fila = {puntero[0], puntero[4], puntero[1], puntero[2], puntero[3], puntero[5], puntero[6]
            };
            cvista.getModelo().addRow(fila);
        }
    }
//    public void cargarDatosTabla() {
//        cvista.getjTableClientes().getRowCount();
//        int cont = 1;
//        ArrayList<String[]> lProductos = cmodelo.obtenerClientes();
//        for (String[] puntero : lProductos) {
//            Object[] fila = {cont, puntero[1], puntero[2], puntero[3], puntero[4], puntero[5], puntero[6]};
//            cvista.getModelo().addRow(fila);
//            cont++;
//
//        }
//    }

    //Recuperar los datos
    public void recuperarClientes() {
        String nombre = cvista.getTxtNombre();
        String email = cvista.getTxtEmail();
        String telefono = cvista.getTxtTelefono();
        String cedula = cvista.getCedula();
        String direccion = cvista.getTxtDireccion();

        // 1. Validar que no haya campos vacíos (se incluyó cedula)
        if (nombre.isEmpty() || email.isEmpty() || telefono.isEmpty() || direccion.isEmpty() || cedula.isEmpty()) {
            JOptionPane.showMessageDialog(cvista, "Por favor llene todos los campos.", "Atención", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. AHORA SÍ SE VALIDA LA CÉDULA
        String resultadoValidacion = cmodelo.validarCedula(cedula);
        if (!"Cédula válida.".equals(resultadoValidacion)) {
            JOptionPane.showMessageDialog(cvista, resultadoValidacion, "Cédula Inválida", JOptionPane.WARNING_MESSAGE);
            return; // Si no es válida, se detiene aquí y NO guarda
        }

        if (!nombre.isEmpty() && !email.isEmpty() && !telefono.isEmpty() && !direccion.isEmpty()) {
            cmodelo.setNombre(nombre);
            cmodelo.setCedula(cedula);
            cmodelo.setDireccion(direccion);
            cmodelo.setEmail(email);
            cmodelo.setTelefono(telefono);
            cmodelo.insertarClientes();
            cargarDatosTabla();

        }
    }

    //Modificar clientes
    public void modificarClientes() {
        int fila = cvista.getjTableClientes().getSelectedRow();
        if (fila >= 0) {

            String cedula = cvista.getCedula();

            // 1. Validar cédula antes de modificar
            String resultadoValidacion = cmodelo.validarCedula(cedula);
            if (!"Cédula válida.".equals(resultadoValidacion)) {
                JOptionPane.showMessageDialog(cvista, resultadoValidacion, "Cédula Inválida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int id = Integer.parseInt(cvista.getModelo().getValueAt(fila, 0).toString());
            cmodelo.setIdPersona(id);
            cmodelo.setNombre(cvista.getTxtNombre());
            cmodelo.setCedula(cvista.getCedula());
            cmodelo.setDireccion(cvista.getTxtDireccion());
            cmodelo.setEmail(cvista.getTxtEmail());
            cmodelo.setTelefono(cvista.getTxtTelefono());
            cmodelo.modificarCliente();
            cargarDatosTabla();
        } else {
            JOptionPane.showMessageDialog(cvista, "Debe seleccionar una fila de la tabla.", "Atención", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    //Desabhilitar clientes
    public void deshabilitarClientes() {
        int fila = cvista.getjTableClientes().getSelectedRow();
        if (fila >= 0) {
            int id = Integer.parseInt(cvista.getModelo().getValueAt(fila, 0).toString());
            cmodelo.setIdPersona(id);
            cmodelo.cambiarEstado("Inactivo");
            cargarDatosTabla();
        }
    }

    //Activar clientes
    public void activarCliente() {
        int fila = cvista.getjTableClientes().getSelectedRow();

        if (fila >= 0) {
            // Obtiene el idPersona de la primera columna de la fila seleccionada
            int id = Integer.parseInt(cvista.getjTableClientes().getValueAt(fila, 0).toString());

            cmodelo.setIdPersona(id);
            if (cmodelo.cambiarEstado("Activo")) {
                javax.swing.JOptionPane.showMessageDialog(cvista, "Cliente activado con éxito.");
                cargarDatosTabla();
            } else {
                javax.swing.JOptionPane.showMessageDialog(cvista, "Error al activar el cliente.");
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(cvista, "Debe seleccionar un cliente de la tabla.");
        }
    }

    //Seleccionar fila
    public void seleccionarFila() {
        int fila = cvista.getjTableClientes().getSelectedRow();
        if (fila >= 0) {
            cvista.setTxtNombre(cvista.getModelo().getValueAt(fila, 2).toString());   //Nombre
            cvista.setCedula(cvista.getModelo().getValueAt(fila, 1).toString());       //Cedula
            cvista.setTxtEmail(cvista.getModelo().getValueAt(fila, 3).toString());     //Email
            cvista.setTxtTelefono(cvista.getModelo().getValueAt(fila, 4).toString());  //Telefono
            cvista.setTxtDireccion(cvista.getModelo().getValueAt(fila, 5).toString()); //Direccion
        }
    }

    public void iniciar() {
        cvista.getBtnCrear().addActionListener(e -> recuperarClientes());
        cvista.getBtnModificar().addActionListener(e -> modificarClientes());
        cvista.getBtnDeshabilitar().addActionListener(e -> deshabilitarClientes());
        cvista.getjTableClientes().getSelectionModel().addListSelectionListener(e -> seleccionarFila());
        cvista.getBtnActivar().addActionListener(e -> activarCliente());
        cvista.setVisible(true);
        this.cargarDatosTabla();
    }
}
