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

    // Instancias auxiliares de los modelos para consultar combos
//    private Cliente clienteModel = new Cliente();
//    private Destino destinoModel = new Destino();
//    private Actividad actividadModel = new Actividad();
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
        int dia = modelo.getRowCount() + 1; // Calcula el día actual (1, 2, 3...)

        //valida si supera los días del viaje
        if (dia > (int) cvista.getSpnDias().getValue()) {
            JOptionPane.showMessageDialog(cvista, "Superó el límite de días del viaje.");
            return;
        }

        //inserta directamente todos los valores en la tabla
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
        cvista.getModeloTabla().setRowCount(0);
        actualizarCalculosTotales();
    }

    public void actualizarCalculosTotales() {
        List<DetalleCotizacion> lista = new ArrayList<>();
        DefaultTableModel modeloTabla = cvista.getModeloTabla();

        // 1. Cargar datos de la tabla al modelo
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            DetalleCotizacion d = new DetalleCotizacion();
            d.setCantidadPersona(Integer.parseInt(modeloTabla.getValueAt(i, 3).toString()));
            d.setPrecioUnitario(Double.parseDouble(modeloTabla.getValueAt(i, 4).toString()));
            lista.add(d);
        }
        cmodelo.setDetalle(lista);

        // 2. Asignar el paquete según la selección
        if (cvista.getRbTodoIncluido().isSelected()) {
            cmodelo.setPaquete(new PaqueteTodoIncluido());
        } else if (cvista.getRbEconomico().isSelected()) {
            cmodelo.setPaquete(new PaqueteEconomico());
        } else {
            cmodelo.setPaquete(null);
        }

        // 3. Calcular con el modelo y enviar directamente a los campos de la vista
        boolean aplicaIVA = cvista.getCbxIVA().isSelected();
        cvista.setTxtCobroExtra(String.format("%.2f", cmodelo.calcularExtraPaquete()));
        cvista.setTxtTotalNeto(String.format("%.2f", cmodelo.calcularTotal(aplicaIVA)));
    }

    public void guardarEnBDD() {
        if (cvista.getModeloTabla().getRowCount() == 0) {
            JOptionPane.showMessageDialog(cvista, "Debe agregar al menos una actividad.");
            return;
        }

        // Sincroniza la lista de detalles y paquetes de la vista hacia el modelo antes de guardar
        actualizarCalculosTotales();

        // 1. Asignar los datos del formulario al modelo
        cmodelo.setDias((int) cvista.getSpnDias().getValue());
        cmodelo.setFecha(LocalDate.now());

        // 2. Obtener los IDs seleccionados
        int idCliente = Integer.parseInt(lClientes.get(cvista.getCmbClientes().getSelectedIndex())[0]);
        int idDestino = Integer.parseInt(lDestinos.get(cvista.getCmbDestinos().getSelectedIndex())[0]);
        boolean aplicaIVA = cvista.getCbxIVA().isSelected();

        // 3. Ejecutar el guardado
        if (cmodelo.guardar(idCliente, idDestino, aplicaIVA)) {
            JOptionPane.showMessageDialog(cvista, "¡Cotización guardada exitosamente en la BDD!");
            limpiarTabla();
        } else {
            JOptionPane.showMessageDialog(cvista, "Error al guardar en la base de datos.");
        }
    }

    // Método iniciar
    public void iniciar() {
        cvista.getCmbClientes().addActionListener(e -> autocompletarCliente());
        cvista.getCmbDestinos().addActionListener(e -> cargarActividadesCombo());
        cvista.getCmbActividades().addActionListener(e -> autocompletarDetallesActividad());
        cvista.getBtnAgregar().addActionListener(e -> agregarDetalleTabla());
        //cvista.getCbxIVA().addActionListener(e -> actualizarTotales());
        cvista.getSpnCantidad().addChangeListener(e -> calcularSubtotalDetalle());
        cvista.getDchFechaSalida().setMinSelectableDate(new java.util.Date());
        cvista.getRbEconomico().addActionListener(e -> actualizarCalculosTotales());
        cvista.getRbTodoIncluido().addActionListener(e -> actualizarCalculosTotales());
        cvista.getCbxIVA().addActionListener(e -> actualizarCalculosTotales());
        cvista.getBtnGuardarBDD().addActionListener(e -> guardarEnBDD());

        cargarClientesCombo();
        cargarDestinosCombo();
        cargarActividadesCombo(); //carga inicial de actividades
        cargarFechaActual();

        cvista.setVisible(true);
    }

}
