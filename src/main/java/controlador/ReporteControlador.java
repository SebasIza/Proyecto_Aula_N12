/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Reporte;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import vista.ReporteVista;

/**
 *
 * @author sebaa
 */
public class ReporteControlador {

    private ReporteVista rvista;
    private Reporte rmodelo;
    private ArrayList<String[]> lClientes;
    private ArrayList<String[]> lDestinos;
    private JFreeChart graficoActual;

    // Constructores
    public ReporteControlador() {
    }

    public ReporteControlador(Reporte rmodelo, ReporteVista rvista) {
        this.rmodelo = rmodelo;
        this.rvista = rvista;
    }

    // Carga nombres de clientes en el combobox
    public void cargarClientesCombo() {
        rvista.getCmbClientes().removeAllItems(); // Limpia los elementos anteriores
        this.lClientes = rmodelo.obtenerClientesCompletos(); // Obtiene clientes desde la BDD
        rvista.getCmbClientes().addItem("Todos los Clientes");

        if (lClientes != null) {
            for (String[] cli : lClientes) {
                rvista.getCmbClientes().addItem(cli[1]); // Añade el nombre del cliente
            }
        }
    }

    // Carga nombres de destinos en el combobox
    public void cargarDestinosCombo() {
        rvista.getCmbDestinos().removeAllItems(); // Limpia el combo de destinos
        this.lDestinos = rmodelo.obtenerDestinosCombo(); // Consulta destinos en la BDD
        rvista.getCmbDestinos().addItem("Todos los Destinos");

        if (lDestinos != null) {
            for (String[] dest : lDestinos) {
                rvista.getCmbDestinos().addItem(dest[1]); // Agrega el nombre del destino
            }
        }
    }

    // Autocompletar datos del cliente seleccionado
    public void autocompletarCliente() {
        int pos = rvista.getCmbClientes().getSelectedIndex();

        if (pos > 0 && lClientes != null && (pos - 1) < lClientes.size()) {
            String[] cliente = lClientes.get(pos - 1);
            rvista.setTxtCedula(cliente[4]);
        } else {
            rvista.setTxtCedula("");
        }
    }

    // Actualiza la tabla de datos y regenera la gráfica
    public void actualizarReporte() {
        // Si las fechas no son válidas, cancela la actualización
        if (!validarFechas()) {
            return;
        }

        int posCli = rvista.getCmbClientes().getSelectedIndex();
        int posDest = rvista.getCmbDestinos().getSelectedIndex();

        int idCliente = (posCli > 0 && lClientes != null) ? Integer.parseInt(lClientes.get(posCli - 1)[0]) : 0;
        int idDestino = (posDest > 0 && lDestinos != null) ? Integer.parseInt(lDestinos.get(posDest - 1)[0]) : 0;

        rmodelo.setIdCliente(idCliente);
        rmodelo.setIdDestino(idDestino);

        rmodelo.setFechaInicio(obtenerFechaFormateada(rvista.getDtFechaInicio()));
        rmodelo.setFechaFin(obtenerFechaFormateada(rvista.getDtFechaFin()));

        ArrayList<String[]> datos = rmodelo.obtenerDatosReporte();

        DefaultTableModel modeloTabla = rvista.getModeloTabla();
        modeloTabla.setRowCount(0);

        if (datos != null) {
            for (String[] fila : datos) {
                modeloTabla.addRow(fila);
            }
        }

        if (datos != null && !datos.isEmpty()) {
            graficoActual = rmodelo.generarGrafico(datos);
            mostrarGraficoEnPanel(graficoActual);
        } else {
            rvista.getPanelGrafico().removeAll();
            rvista.getPanelGrafico().repaint();
        }
    }

    // Dibuja el gráfico dentro del JPanel
    private void mostrarGraficoEnPanel(JFreeChart grafico) {
        ChartPanel chartPanel = new ChartPanel(grafico);
        chartPanel.setPreferredSize(rvista.getPanelGrafico().getSize());

        rvista.getPanelGrafico().removeAll();
        rvista.getPanelGrafico().setLayout(new BorderLayout());
        rvista.getPanelGrafico().add(chartPanel, BorderLayout.CENTER);
        rvista.getPanelGrafico().validate();
        rvista.getPanelGrafico().repaint();
    }

    // Exportar el reporte a PDF
    public void exportarPDF() {
        ArrayList<String[]> datos = rmodelo.obtenerDatosReporte();

        if (datos == null || datos.isEmpty()) {
            JOptionPane.showMessageDialog(rvista, "No hay datos para exportar.");
            return;
        }

        GenerarReportePDF.generar(datos, graficoActual, "Reporte_Cotizaciones.pdf");
    }

    private String obtenerFechaFormateada(com.toedter.calendar.JDateChooser chooser) {
        if (chooser != null && chooser.getDate() != null) {
            return new java.text.SimpleDateFormat("yyyy-MM-dd").format(chooser.getDate());
        }
        return "";
    }

    private boolean validarFechas() {
        java.util.Date inicio = rvista.getDtFechaInicio().getDate();
        java.util.Date fin = rvista.getDtFechaFin().getDate();

        if (fin != null) {
            java.time.LocalDate fechaFin = fin.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
            java.time.LocalDate hoy = java.time.LocalDate.now();

            // Validar que la fecha fin no se pase de hoy
            if (fechaFin.isAfter(hoy)) {
                JOptionPane.showMessageDialog(rvista, "La fecha fin no puede ser posterior al día de hoy.", "Fecha Inválida", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }

        // Validar que fecha fin no sea menor a fecha inicio
        if (inicio != null && fin != null && fin.before(inicio)) {
            JOptionPane.showMessageDialog(rvista, "La fecha fin no puede ser menor a la fecha de inicio.", "Rango Inválido", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    // Método iniciar
    public void iniciar() {
        rvista.getDtFechaFin().setMaxSelectableDate(new java.util.Date());

        rvista.getBtnExportarPDF().addActionListener(e -> exportarPDF());
        rvista.getCmbClientes().addActionListener(e -> {
            autocompletarCliente();
            actualizarReporte();
        });
        rvista.getCmbDestinos().addActionListener(e -> actualizarReporte());

        rvista.getDtFechaInicio().addPropertyChangeListener("date", e -> {
            if (rvista.getDtFechaInicio().getDate() != null) {
                rvista.getDtFechaFin().setMinSelectableDate(rvista.getDtFechaInicio().getDate());
            }
            actualizarReporte();
        });

        rvista.getDtFechaFin().addPropertyChangeListener("date", e -> actualizarReporte());
        cargarClientesCombo();
        cargarDestinosCombo();
        autocompletarCliente();
        actualizarReporte();

        rvista.setVisible(true);
    }
}
