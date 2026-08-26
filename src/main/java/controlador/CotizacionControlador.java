/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import modelo.Actividad;
import modelo.Cliente;
import modelo.Cotizacion;
import modelo.Destino;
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
    private Cliente clienteModel = new Cliente();
    private Destino destinoModel = new Destino();
    private Actividad actividadModel = new Actividad();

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
        this.lClientes = clienteModel.obtenerClientesActivos();
        for (String[] puntero : lClientes) {
            cvista.getCmbClientes().addItem(puntero[1]);
        }
    }

    //autocompletar datos del cliente seleccionado
    public void autocompletarCliente() {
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
        this.lDestinos = destinoModel.obtenerDestinosActivos();
        for (String[] puntero : lDestinos) {
            cvista.getCmbDestinos().addItem(puntero[1]);
        }
    }

    //llena el combo de actividades con el destino elegido
    public void cargarActividadesCombo() {
        cvista.getCmbActividades().removeAllItems();
        int pos = cvista.getCmbDestinos().getSelectedIndex();

        if (pos >= 0 && lDestinos != null && pos < lDestinos.size()) {
            int idDestino = Integer.parseInt(lDestinos.get(pos)[0]);
            this.lActividades = actividadModel.obtenerActividadesPorDestino(idDestino);

            for (String[] act : lActividades) {
                cvista.getCmbActividades().addItem(act[1]); // Muestra nombre
            }
        }
    }

    //autocompleta el proveedor y el precio unitario
    public void autocompletarDetallesActividad() {
        int pos = cvista.getCmbActividades().getSelectedIndex();

        if (pos >= 0 && lActividades != null && pos < lActividades.size()) {
            String[] actividad = lActividades.get(pos);
            cvista.setTxtProveedor(actividad[2]); // proveedor
            cvista.setTxtPrecio(actividad[3]);    // precio_unitario
        } else {
            cvista.setTxtProveedor("");
            cvista.setTxtPrecio("");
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
//    public void calcularSubtotalDetalle() {
//        try {
//            int cantidad = (int) cvista.getSpnCantidad().getValue();
//            String precioTexto = cvista.getTxtPrecio(); 
//
//            if (!precioTexto.isEmpty()) {
//                double precio = Double.parseDouble(precioTexto);
//                double subtotal = cantidad * precio;
//                cvista.setTxtSubtotal(String.format("%.2f", subtotal)); 
//            } else {
//                cvista.setTxtSubtotal("0.00");
//            }
//        } catch (NumberFormatException e) {
//            cvista.setTxtSubtotal("0.00");
//        }
//    }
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

    // Método iniciar
    public void iniciar() {
        cvista.getCmbClientes().addActionListener(e -> autocompletarCliente());
        // Al cambiar el destino, se vuelven a cargar las actividades
        cvista.getCmbDestinos().addActionListener(e -> cargarActividadesCombo());
        // Al seleccionar una actividad, se llenan los campos de precio y proveedor
        cvista.getCmbActividades().addActionListener(e -> autocompletarDetallesActividad());
        cvista.getBtnAgregar().addActionListener(e -> agregarDetalleTabla());
        cvista.getCbxIVA().addActionListener(e -> actualizarTotales());
        cvista.getSpnCantidad().addChangeListener(e -> calcularSubtotalDetalle());

        configurarTabla();
        cargarClientesCombo();
        cargarDestinosCombo();
        cargarActividadesCombo(); // Carga inicial de actividades
        cargarFechaActual();

        cvista.setVisible(true);
    }

//auxiliares para evitar errores de compilación
    private void configurarTabla() {
        // Configuración de modelo de tabla
    }

    private void agregarDetalleTabla() {
        // Lógica para agregar la fila seleccionada a la JTable
    }

    private void actualizarTotales() {
        // Lógica para recalcular Subtotal, IVA y Total Neto
    }
}
