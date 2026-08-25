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
    private ArrayList<String[]> lDestinos;
    private ArrayList<String[]> lActividades;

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
            cvista.setTxtEmail(cliente[2]);
            cvista.setTxtTelefono(cliente[3]);
            cvista.setTxtCedula(cliente[4]);
            cvista.setTxtDireccion(cliente[5]);
        }
    }

    // 1. Llenar el combo de Destinos (Ubicado en la Cabecera)
    public void cargarDestinosCombo() {
        cvista.getCmbDestinos().removeAllItems();
        lDestinos = cmodelo.obtenerDestinos();

        for (String[] destino : lDestinos) {
            cvista.getCmbDestinos().addItem(destino[1]); // Muestra nombre del destino
        }
    }

    // 2. Al cambiar el Destino, recargar el combo de Actividades (En el Detalle)
    public void cargarActividadesCombo() {
        cvista.getCmbActividades().removeAllItems();
        int pos = cvista.getCmbDestinos().getSelectedIndex();

        if (pos >= 0 && lDestinos != null && pos < lDestinos.size()) {
            int idDestino = Integer.parseInt(lDestinos.get(pos)[0]);
            lActividades = cmodelo.obtenerActividadesPorDestino(idDestino);

            for (String[] actividad : lActividades) {
                cvista.getCmbActividades().addItem(actividad[1]); // Muestra nombre de la actividad
            }
        }
    }

    // 3. Al seleccionar una Actividad, autocompletar su Precio Unitario
    public void autocompletarPrecioActividad() {
        int pos = cvista.getCmbActividades().getSelectedIndex();

        if (pos >= 0 && lActividades != null && pos < lActividades.size()) {
            String precio = lActividades.get(pos)[2];
            cvista.setTxtPrecio(precio); // Coloca el precio de la actividad seleccionada
        }
    }

    // Método iniciar
    // 4. Método de inicio del controlador con escuchadores (Listeners)
    // Método iniciar corregido
    public void iniciar() {
        cvista.getCmbClientes().addActionListener(e -> autocompletarCliente());
        cvista.getCmbDestinos().addActionListener(e -> cargarActividadesCombo());
        cvista.getCmbActividades().addActionListener(e -> autocompletarPrecioActividad());
        cvista.getBtnAgregar().addActionListener(e -> agregarDetalleTabla());
        cvista.getCbxIVA().addActionListener(e -> actualizarTotales());
        cvista.setVisible(true);
        configurarTabla();       
        cargarClientesCombo();
        cargarDestinosCombo();
    }

// Métodos auxiliares para evitar errores de compilación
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
