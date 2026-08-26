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
        dvista.getModelo().setRowCount(0);
        ArrayList<String[]> lClientes = dmodelo.obtenerDestinos();
        for (String[] puntero : lClientes) {
            Object[] fila = {puntero[0], puntero[1], puntero[2], puntero[3]
            };
            dvista.getModelo().addRow(fila);
        }
    }

    //Recuperar los datos
    public void recuperarDestinos() {
        String nombre = dvista.getTxtNombreDestino();
        String pais = dvista.getTxtPais();

        if (!nombre.isEmpty() && !pais.isEmpty()) {
            dmodelo.setNombre(nombre);
            dmodelo.setPais(pais);
            dmodelo.insertarClientes();
            cargarDatosTabla();

        }
    }

    //Modificar destinos
    public void modificarDestinos() {
        int fila = dvista.getjTableDestinos().getSelectedRow();
        if (fila >= 0) {
            int id = Integer.parseInt(dvista.getModelo().getValueAt(fila, 0).toString());
            dmodelo.setIdDestino(id);
            dmodelo.setNombre(dvista.getTxtNombreDestino());
            dmodelo.setPais(dvista.getTxtPais());
            dmodelo.modificarDestino();
            cargarDatosTabla();
        }
    }

    //Desabhilitar destinos
    public void deshabilitarDestinos() {
        int fila = dvista.getjTableDestinos().getSelectedRow();
        if (fila >= 0) {
            int id = Integer.parseInt(dvista.getModelo().getValueAt(fila, 0).toString());
            dmodelo.setIdDestino(id);
            dmodelo.cambiarEstadoD("Inactivo");
            cargarDatosTabla();
        }
    }

    //Activar destinos
    public void activarDestino() {
        int fila = dvista.getjTableDestinos().getSelectedRow();

        if (fila >= 0) {
            int idDestino = Integer.parseInt(dvista.getjTableDestinos().getValueAt(fila, 0).toString());

            dmodelo.setIdDestino(idDestino);
            if (dmodelo.cambiarEstadoD("Activo")) {
                javax.swing.JOptionPane.showMessageDialog(dvista, "Destino activado con éxito.");
                cargarDatosTabla();
            } else {
                javax.swing.JOptionPane.showMessageDialog(dvista, "Error al activar el destino.");
            }
        } else {
            javax.swing.JOptionPane.showMessageDialog(dvista, "Debe seleccionar un destino de la tabla.");
        }
    }

    //Seleccionar fila
    public void seleccionarFila() {
        int fila = dvista.getjTableDestinos().getSelectedRow();
        if (fila >= 0) {
            dvista.setTxtNombreDestino(dvista.getModelo().getValueAt(fila, 1).toString());   // columna nombre
            dvista.setTxtPais(dvista.getModelo().getValueAt(fila, 2).toString());       // columna pais
        }
    }

    public void iniciar() {
        dvista.getBtnCrear().addActionListener(e -> recuperarDestinos());
        dvista.getBtnModificar().addActionListener(e -> modificarDestinos());
        dvista.getBtnDeshabilitar().addActionListener(e -> deshabilitarDestinos());
        dvista.getjTableDestinos().getSelectionModel().addListSelectionListener(e -> seleccionarFila());
        dvista.getBtnActivar().addActionListener(e -> activarDestino());
        dvista.setVisible(true);
        this.cargarDatosTabla();
    }

}
