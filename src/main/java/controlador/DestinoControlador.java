/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import modelo.Destino;
import vista.DestinoVista;

/**
 *
 * @author sebaa
 */
public class DestinoControlador {

    private Destino dmodelo;
    private DestinoVista dvista;
    //Constructores

    public DestinoControlador() {
    }

    public DestinoControlador(Destino dmodelo, DestinoVista dvista) {
        this.dmodelo = dmodelo;
        this.dvista = dvista;
    }

    //Obtener destinos
    public void cargarDatosTabla() {
        dvista.getModelo().setRowCount(0);// Limpia las filas actuales de la tabla
        ArrayList<String[]> lClientes = dmodelo.obtenerDestinos();// Consulta la lista de destinos en la BDD
        for (String[] puntero : lClientes) {
            Object[] fila = {puntero[0], puntero[1], puntero[2], puntero[3]// Armado de fila
            };
            dvista.getModelo().addRow(fila);// Agrega la fila al modelo de la tabla
        }
    }

    //Crear un nuevo destino
    public void recuperarDestinos() {
        String nombre = dvista.getTxtNombreDestino();// Obtiene el nombre del destino
        String pais = dvista.getTxtPais();// Obtiene el país del destino

        // Valida que ambos campos contengan información
        if (!nombre.isEmpty() && !pais.isEmpty()) {
            dmodelo.setNombre(nombre);// Asigna el nombre al modelo
            dmodelo.setPais(pais);// Asigna el país al modelo
            dmodelo.insertarDestino();// Inserta el destino en MySQL
            cargarDatosTabla();// Refresca la tabla visual

        }
    }

    //Modificar destinos
    public void modificarDestinos() {
        int fila = dvista.getjTableDestinos().getSelectedRow();
        if (fila >= 0) {
            int id = Integer.parseInt(dvista.getModelo().getValueAt(fila, 0).toString());
            dmodelo.setIdDestino(id);
            dmodelo.setNombre(dvista.getTxtNombreDestino());// Actualiza el nombre desde la interfaz
            dmodelo.setPais(dvista.getTxtPais());// Actualiza el país desde la interfaz
            dmodelo.modificarDestino();// Guarda los cambios en MySQL
            cargarDatosTabla();// Refresca la tabla
        }
    }

    //Desabhilitar destinos
    public void deshabilitarDestinos() {
        int fila = dvista.getjTableDestinos().getSelectedRow();// Detecta la fila seleccionada
        if (fila >= 0) {
            int id = Integer.parseInt(dvista.getModelo().getValueAt(fila, 0).toString());// Obtiene el ID seleccionado
            dmodelo.setIdDestino(id);
            dmodelo.cambiarEstadoD("Inactivo");// Cambia el estado a Inactivo en MySQL
            cargarDatosTabla();// Refresca la tabla
        }
    }

    //Activar destinos
    public void activarDestino() {
        int fila = dvista.getjTableDestinos().getSelectedRow();

        if (fila >= 0) {
            // Lee el ID directamente desde el modelo de datos para evitar errores de ordenamiento visual
            int idDestino = Integer.parseInt(dvista.getModelo().getValueAt(fila, 0).toString());

            dmodelo.setIdDestino(idDestino);
            if (dmodelo.cambiarEstadoD("Activo")) {// Cambia el estado a Activo
                cargarDatosTabla();// Refresca la tabla
            } else {
                javax.swing.JOptionPane.showMessageDialog(dvista, "Error al activar el destino.");
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(dvista, "Debe seleccionar un destino de la tabla.");
        }
    }

    //Seleccionar fila y pasar a las campos de texto
    public void seleccionarFila() {
        int fila = dvista.getjTableDestinos().getSelectedRow();
        if (fila >= 0) {
            dvista.setTxtNombreDestino(dvista.getModelo().getValueAt(fila, 1).toString());   // Asigna el nombre al campo
            dvista.setTxtPais(dvista.getModelo().getValueAt(fila, 2).toString());      // Asigna el país al campo
        }
    }

    public void iniciar() {
        dvista.getBtnCrear().addActionListener(e -> recuperarDestinos());
        dvista.getBtnModificar().addActionListener(e -> modificarDestinos());
        dvista.getBtnDeshabilitar().addActionListener(e -> deshabilitarDestinos());
        dvista.getjTableDestinos().getSelectionModel().addListSelectionListener(e -> seleccionarFila());
        dvista.getBtnActivar().addActionListener(e -> activarDestino());
        dvista.setVisible(true);
        this.cargarDatosTabla();// Carga la tabla al abrir la vista
    }

}
