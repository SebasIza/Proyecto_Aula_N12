/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import modelo.Actividad;
import modelo.Cliente;
import modelo.Cotizacion;
import modelo.Destino;
import modelo.DetalleCotizacion;
import modelo.PaqueteEconomico;
import modelo.PaqueteTodoIncluido;
import vista.CotizacionVista;

/**
 *
 * @author sebaa
 */
public class CotizacionControlador {

    private CotizacionVista cvista;
    private Cotizacion cmodelo;
    private ArrayList<String[]> lClientes;
    private ArrayList<String[]> lDestinos;
    private ArrayList<String[]> lActividades;
    private ArrayList<DetalleCotizacion> listaDetallesCotizacion = new ArrayList<>();

    // Constructores
    public CotizacionControlador() {
    }

    public CotizacionControlador(Cotizacion cmodelo, CotizacionVista cvista) {
        this.cmodelo = cmodelo;
        this.cvista = cvista;

        //se ejecutan al iniciar la ventana
        this.cargarFechaActual();
        this.configurarSpinner();
    }

    //carga nombres de clientes en el combobox
    public void cargarClientesCombo() {
        cvista.getCmbClientes().removeAllItems();
        this.lClientes = cmodelo.obtenerClientesActivos();
        for (String[] puntero : lClientes) {
            cvista.getCmbClientes().addItem(puntero[1]);

        }
    }

    //autocompletar datos del cliente seleccionado
    public void autocompletarCliente() {
        limpiarTabla(); //vacia los detalles al cambiar cliente
        int pos = cvista.getCmbClientes().getSelectedIndex();

        if (pos >= 0 && lClientes != null && pos < lClientes.size()) {
            String[] cliente = lClientes.get(pos);
            cvista.setTxtEmail(cliente[2]);
            cvista.setTxtTelefono(cliente[3]);
            cvista.setTxtCedula(cliente[4]);
            cvista.setTxtDireccion(cliente[5]);
        }
    }

    //llenar el combobox de destinos
    public void cargarDestinosCombo() {
        cvista.getCmbDestinos().removeAllItems();
        this.lDestinos = cmodelo.obtenerDestinosActivos();
        for (String[] puntero : lDestinos) {
            cvista.getCmbDestinos().addItem(puntero[1]);
        }
    }

    //autocompletar el país del destino seleccionado
    public void autocompletarDestino() {
        int pos = cvista.getCmbDestinos().getSelectedIndex();

        if (pos >= 0 && lDestinos != null && pos < lDestinos.size()) {
            String[] destino = lDestinos.get(pos);
            // destino[2] es el país (según el orden de tu consulta SQL)
            cvista.setTxtPais(destino[2]);
        } else {
            cvista.setTxtPais("");
        }
    }

    //llena el combo de actividades con el destino elegido
    public void cargarActividadesCombo() {
        cvista.getCmbActividades().removeAllItems();
        limpiarTabla(); //vacia los detalles al cambiar destino
        int pos = cvista.getCmbDestinos().getSelectedIndex();

        if (pos >= 0 && lDestinos != null && pos < lDestinos.size()) {
            int idDestino = Integer.parseInt(lDestinos.get(pos)[0]);
            this.lActividades = cmodelo.obtenerActividadesPorDestino(idDestino);

            for (String[] act : lActividades) {
                cvista.getCmbActividades().addItem(act[1]); // Muestra nombre
            }
        }

        //bloquea el botón + si no hay actividades
        boolean hayActividades = lActividades != null && !lActividades.isEmpty();
        cvista.getBtnAgregar().setEnabled(hayActividades);

        if (!hayActividades) {
            autocompletarDetallesActividad();
        }
    }

    //autocompleta el proveedor y el precio unitario
    public void autocompletarDetallesActividad() {
        int pos = cvista.getCmbActividades().getSelectedIndex();

        if (pos >= 0 && lActividades != null && pos < lActividades.size()) {
            String[] actividad = lActividades.get(pos);
            cvista.setTxtProveedor(actividad[2]); //proveedor
            cvista.setTxtPrecio(actividad[3]);    //precio_unitario
        } else {
            cvista.setTxtProveedor("");
            cvista.setTxtPrecio("");
            cvista.setTxtSubtotal("0.00"); //blanquea el subtotal acumulado
        }
    }

    //configurar el spinner
    private void configurarSpinner() {
        SpinnerNumberModel nm = new SpinnerNumberModel(0, 0, 100, 1);
        cvista.getSpnCantidad().setModel(nm);

        JFormattedTextField txt = ((JSpinner.DefaultEditor) cvista.getSpnCantidad().getEditor()).getTextField();
        txt.setEditable(false);
    }

    // Cantidad x Precio
    public void calcularSubtotalDetalle() {
        try {
            int cantidad = (int) cvista.getSpnCantidad().getValue();
            double precio = Double.parseDouble(cvista.getTxtPrecio());

            cvista.setTxtSubtotal(String.format("%.2f", cantidad * precio));
        } catch (Exception e) {
            cvista.setTxtSubtotal("0.00");
        }
    }

    //autocompletar fecha actual
    public void cargarFechaActual() {
        LocalDate fechaHoy = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        cvista.getTxtFecha().setText(fechaHoy.format(formato));
    }

    //agrega detalle a la tabla con los dias
    private void agregarDetalleTabla() {
        DefaultTableModel modelo = cvista.getModeloTabla();
        int dia = modelo.getRowCount() + 1;

        int totalDias = 0;
        try {
            totalDias = Integer.parseInt(cvista.getTxtDiasAutomatico().getText());
        } catch (NumberFormatException e) {
            totalDias = 0;
        }
        if (dia > totalDias) {
            JOptionPane.showMessageDialog(cvista, "Superó el límite de días del viaje.");
            return;
        }
        
        //cantidad de personas sea mayor a 0
        int cantidad = (int) cvista.getSpnCantidad().getValue();
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(cvista, "La cantidad de personas debe ser mayor a 0.");
            return;
        }

        //guarda el ID real de la actividad seleccionada
        int posAct = cvista.getCmbActividades().getSelectedIndex();
        if (posAct >= 0 && lActividades != null) {
            int idActividadReal = Integer.parseInt(lActividades.get(posAct)[0]);

            DetalleCotizacion d = new DetalleCotizacion();
            d.setDia(dia);

            Actividad act = new Actividad();
            act.setIdActividad(idActividadReal);
            act.setNombreAct(cvista.getCmbActividades().getSelectedItem().toString());
            d.setActividad(act);

            d.setCantidadPersona((int) cvista.getSpnCantidad().getValue());
            d.setPrecioUnitario(Double.parseDouble(cvista.getTxtPrecio()));

            listaDetallesCotizacion.add(d); // Se añade a la lista
        }

        modelo.addRow(new Object[]{
            "Día " + dia,
            cvista.getCmbActividades().getSelectedItem(),
            cvista.getTxtProveedor(),
            cvista.getSpnCantidad().getValue(),
            cvista.getTxtPrecio(),
            cvista.getTxtSubtotal()
        });
        actualizarCalculosTotales();
    }

    //limpiar tabla del detalle
    public void limpiarTabla() {
        listaDetallesCotizacion.clear();
        cvista.getModeloTabla().setRowCount(0);
        actualizarCalculosTotales();
    }

    public void actualizarCalculosTotales() {
        // Le pasamos la lista que llenamos en agregarDetalleTabla()
        cmodelo.setDetalle(listaDetallesCotizacion);

        // Asignación de paquete
        if (cvista.getRbTodoIncluido().isSelected()) {
            cmodelo.setPaquete(new PaqueteTodoIncluido());
        } else if (cvista.getRbEconomico().isSelected()) {
            cmodelo.setPaquete(new PaqueteEconomico());
        } else {
            cmodelo.setPaquete(null);
        }

        // Cálculo y muestra de montos
        boolean iva = cvista.getCbxIVA().isSelected();
        cvista.setTxtCobroExtra(String.format("%.2f", cmodelo.calcularExtraPaquete()));
        cvista.setTxtTotalNeto(String.format("%.2f", cmodelo.calcularTotal(iva)));
    }

    public void calcularDiasViaje() {
        if (cvista.getDchFechaSalida().getDate() != null) {
            cvista.getDchFechaRegreso().setMinSelectableDate(cvista.getDchFechaSalida().getDate());

            if (cvista.getDchFechaRegreso().getDate() != null) {
                // Convierte a LocalDate para ignorar las horas y minutos
                java.time.LocalDate fechaSalida = cvista.getDchFechaSalida().getDate().toInstant()
                        .atZone(java.time.ZoneId.systemDefault()).toLocalDate();
                java.time.LocalDate fechaRegreso = cvista.getDchFechaRegreso().getDate().toInstant()
                        .atZone(java.time.ZoneId.systemDefault()).toLocalDate();

                if (!fechaRegreso.isAfter(fechaSalida)) {
                    cvista.getDchFechaRegreso().setDate(null);
                    cvista.getTxtDiasAutomatico().setText("0");
                    return;
                }

                // Calcula la diferencia exacta en días calendario
                long dias = java.time.temporal.ChronoUnit.DAYS.between(fechaSalida, fechaRegreso);
                cvista.getTxtDiasAutomatico().setText(String.valueOf(dias));
            }
        }
    }

    public void guardarEnBDD() {
        if (cvista.getDchFechaSalida().getDate() == null || cvista.getDchFechaRegreso().getDate() == null) {
            JOptionPane.showMessageDialog(cvista, "Seleccione las fechas de salida y regreso.");
            return;
        }
        if (cvista.getModeloTabla().getRowCount() == 0) {
            JOptionPane.showMessageDialog(cvista, "Debe agregar al menos una actividad.");
            return;
        }

        // Convertir y pasar fechas al modelo
        cmodelo.setFechaSalida(cvista.getDchFechaSalida().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setFechaRegreso(cvista.getDchFechaRegreso().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setFecha(LocalDate.now());

        try {
            cmodelo.setDias(Integer.parseInt(cvista.getTxtDiasAutomatico().getText()));
        } catch (NumberFormatException e) {
            cmodelo.setDias(0);
        }

        actualizarCalculosTotales();

        int idCliente = Integer.parseInt(lClientes.get(cvista.getCmbClientes().getSelectedIndex())[0]);
        int idDestino = Integer.parseInt(lDestinos.get(cvista.getCmbDestinos().getSelectedIndex())[0]);

        if (cmodelo.guardar(idCliente, idDestino, cvista.getCbxIVA().isSelected())) {
            JOptionPane.showMessageDialog(cvista, "¡Cotización guardada exitosamente!");
        } else {
            JOptionPane.showMessageDialog(cvista, "Error al guardar en la base de datos.");
        }
    }

    public void exportarPDF() {
        if (cvista.getModeloTabla().getRowCount() == 0 || cvista.getDchFechaSalida().getDate() == null || cvista.getDchFechaRegreso().getDate() == null) {
            JOptionPane.showMessageDialog(cvista, "Complete las fechas y agregue actividades.");
            return;
        }

        cmodelo.setFechaSalida(cvista.getDchFechaSalida().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setFechaRegreso(cvista.getDchFechaRegreso().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setDias(Integer.parseInt(cvista.getTxtDiasAutomatico().getText()));
        actualizarCalculosTotales();

        // Extraer datos directamente
        int pos = cvista.getCmbDestinos().getSelectedIndex();
        String cliente = cvista.getCmbClientes().getSelectedItem().toString();
        String destino = lDestinos.get(pos)[1]; // Nombre del destino
        String pais = lDestinos.get(pos)[2];    // País del destino

        // Llamar al generador con el país
        GenerarPDF.generar(cmodelo, cliente, destino, pais);
    }

    // Método iniciar
    public void iniciar() {
        cvista.getCmbClientes().addActionListener(e -> autocompletarCliente());
        //cvista.getCmbDestinos().addActionListener(e -> cargarActividadesCombo());
        cvista.getCmbActividades().addActionListener(e -> autocompletarDetallesActividad());
        cvista.getBtnAgregar().addActionListener(e -> agregarDetalleTabla());
        cvista.getSpnCantidad().addChangeListener(e -> calcularSubtotalDetalle());
        cvista.getDchFechaSalida().setMinSelectableDate(new java.util.Date());
        cvista.getDchFechaSalida().addPropertyChangeListener("date", e -> calcularDiasViaje());
        cvista.getDchFechaRegreso().addPropertyChangeListener("date", e -> calcularDiasViaje());
        cvista.getRbEconomico().addActionListener(e -> actualizarCalculosTotales());
        cvista.getRbTodoIncluido().addActionListener(e -> actualizarCalculosTotales());
        cvista.getCbxIVA().addActionListener(e -> actualizarCalculosTotales());
        cvista.getBtnGuardarBDD().addActionListener(e -> guardarEnBDD());
        cvista.getBtnExportarPDF().addActionListener(e -> exportarPDF());
        cvista.getCmbDestinos().addActionListener(e -> {
            autocompletarDestino();
            cargarActividadesCombo();
        });

        cargarClientesCombo();
        cargarDestinosCombo();
        cargarActividadesCombo(); //carga inicial de actividades
        cargarFechaActual();
        autocompletarDestino();

        cvista.setVisible(true);
    }

}
