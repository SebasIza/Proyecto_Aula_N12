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

    //Carga nombres de clientes en el combobox
    public void cargarClientesCombo() {
        cvista.getCmbClientes().removeAllItems();// Limpia los elementos anteriores
        this.lClientes = cmodelo.obtenerClientesActivos();// Obtiene la lista de clientes activos desde la base de datos
        for (String[] puntero : lClientes) {
            cvista.getCmbClientes().addItem(puntero[1]);// Añade solo el nombre del cliente al combo

        }
    }

    //Autocompletar datos del cliente seleccionado
    public void autocompletarCliente() {
        limpiarTabla(); //Vacia los detalles al cambiar cliente
        int pos = cvista.getCmbClientes().getSelectedIndex();// Obtiene el índice seleccionado

        if (pos >= 0 && lClientes != null && pos < lClientes.size()) {
            String[] cliente = lClientes.get(pos);
            cvista.setTxtEmail(cliente[2]);// Asigna email al campo de texto
            cvista.setTxtTelefono(cliente[3]);// Asigna teléfono
            cvista.setTxtCedula(cliente[4]);// Asigna cédula
            cvista.setTxtDireccion(cliente[5]);// Asigna dirección
        }
    }

    //Llena el combobox de destinos
    public void cargarDestinosCombo() {
        cvista.getCmbDestinos().removeAllItems();// Limpia el combo de destinos
        this.lDestinos = cmodelo.obtenerDestinosActivos();// Consulta destinos activos en la BDD
        for (String[] puntero : lDestinos) {
            cvista.getCmbDestinos().addItem(puntero[1]);// Agrega el nombre del destino
        }
    }

    //Autocompleta el país del destino seleccionado
    public void autocompletarDestino() {
        int pos = cvista.getCmbDestinos().getSelectedIndex();

        if (pos >= 0 && lDestinos != null && pos < lDestinos.size()) {
            String[] destino = lDestinos.get(pos);
            cvista.setTxtPais(destino[2]);// Asigna el país asignado al destino
        } else {
            cvista.setTxtPais("");// Deja el campo en blanco si no hay selección
        }
    }

    //Llena el combo de actividades con el destino elegido
    public void cargarActividadesCombo() {
        cvista.getCmbActividades().removeAllItems();// Limpia el combo de actividades
        limpiarTabla(); //vacia los detalles al cambiar destino
        int pos = cvista.getCmbDestinos().getSelectedIndex();

        if (pos >= 0 && lDestinos != null && pos < lDestinos.size()) {
            int idDestino = Integer.parseInt(lDestinos.get(pos)[0]);// Obtiene la ID del destino seleccionado
            this.lActividades = cmodelo.obtenerActividadesPorDestino(idDestino);// Filtra actividades por destino

            for (String[] act : lActividades) {
                cvista.getCmbActividades().addItem(act[1]); // Agrega el nombre de la actividad
            }
        }

        // Deshabilita el botón de agregar si el destino no posee actividades registradas
        boolean hayActividades = lActividades != null && !lActividades.isEmpty();
        cvista.getBtnAgregar().setEnabled(hayActividades);

        if (!hayActividades) {
            autocompletarDetallesActividad();// Limpia los campos de precio y proveedor
        }
    }

    //Autocompleta el proveedor y el precio unitario segun la actividad seleccionada
    public void autocompletarDetallesActividad() {
        int pos = cvista.getCmbActividades().getSelectedIndex();

        if (pos >= 0 && lActividades != null && pos < lActividades.size()) {
            String[] actividad = lActividades.get(pos);
            cvista.setTxtProveedor(actividad[2]); // Asigna el proveedor
            cvista.setTxtPrecio(actividad[3]);    // Asigna el precio unitario
        } else {
            cvista.setTxtProveedor("");
            cvista.setTxtPrecio("");
            cvista.setTxtSubtotal("0.00"); // Reinicia el subtotal
        }
    }

    //Configura el spinner de cantidad
    private void configurarSpinner() {
        SpinnerNumberModel nm = new SpinnerNumberModel(0, 0, 100, 1);// Rango de 0 a 100 personas
        cvista.getSpnCantidad().setModel(nm);
        
        // Bloquea la edición manual por teclado para evitar valores erróneos
        JFormattedTextField txt = ((JSpinner.DefaultEditor) cvista.getSpnCantidad().getEditor()).getTextField();
        txt.setEditable(false);
    }

    //Calculo del subtotal de la fila (Cantidad x Precio)
    public void calcularSubtotalDetalle() {
        try {
            int cantidad = (int) cvista.getSpnCantidad().getValue();
            double precio = Double.parseDouble(cvista.getTxtPrecio());

            cvista.setTxtSubtotal(String.format("%.2f", cantidad * precio));// Calcula y da formato decimal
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

    //Agrega detalle a la tabla 
    private void agregarDetalleTabla() {
        DefaultTableModel modelo = cvista.getModeloTabla();
        int dia = modelo.getRowCount() + 1;// Incrementa correlativamente el número de día

        int totalDias = 0;
        try {
            totalDias = Integer.parseInt(cvista.getTxtDiasAutomatico().getText());
        } catch (NumberFormatException e) {
            totalDias = 0;
        }
        // Controla que el número de actividad agregada no supere los días del viaje
        if (dia > totalDias) {
            JOptionPane.showMessageDialog(cvista, "Superó el límite de días del viaje.");
            return;
        }
        
        // Valida que la cantidad seleccionada sea mayor a cero
        int cantidad = (int) cvista.getSpnCantidad().getValue();
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(cvista, "La cantidad de personas debe ser mayor a 0.");
            return;
        }

        //Guarda el ID real de la actividad seleccionada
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

            listaDetallesCotizacion.add(d); // Inserta el detalle en la lista
        }
        // Muestra la fila visualmente en la tabla
        modelo.addRow(new Object[]{
            "Día " + dia,
            cvista.getCmbActividades().getSelectedItem(),
            cvista.getTxtProveedor(),
            cvista.getSpnCantidad().getValue(),
            cvista.getTxtPrecio(),
            cvista.getTxtSubtotal()
        });
        actualizarCalculosTotales();// Recalcula recargos y totales
    }

    //Limpia la tabla de detalle
    public void limpiarTabla() {
        listaDetallesCotizacion.clear();
        cvista.getModeloTabla().setRowCount(0);// Vacía las filas visuales de la tabl
        actualizarCalculosTotales();// Restablece los contadores
    }

    //Calculo de recargos y total de la cotizacion
    public void actualizarCalculosTotales() {
        //Pasa la lista que llenamos en agregarDetalleTabla()
        cmodelo.setDetalle(listaDetallesCotizacion);

        // Determina qué subtipo de paquete se asigna
        if (cvista.getRbTodoIncluido().isSelected()) {
            cmodelo.setPaquete(new PaqueteTodoIncluido());
        } else if (cvista.getRbEconomico().isSelected()) {
            cmodelo.setPaquete(new PaqueteEconomico());
        } else {
            cmodelo.setPaquete(null);
        }

        // Evalúa la casilla del IVA y actualiza los campos numéricos de la interfaz
        boolean iva = cvista.getCbxIVA().isSelected();
        cvista.setTxtCobroExtra(String.format("%.2f", cmodelo.calcularExtraPaquete()));
        cvista.setTxtTotalNeto(String.format("%.2f", cmodelo.calcularTotal(iva)));
    }

    //Calculo automatico de dias del viaje segun las fechas seleccionada
    public void calcularDiasViaje() {
        if (cvista.getDchFechaSalida().getDate() != null) {
            cvista.getDchFechaRegreso().setMinSelectableDate(cvista.getDchFechaSalida().getDate());

            if (cvista.getDchFechaRegreso().getDate() != null) {
                // Convierte objetos Date a LocalDate para comparar únicamente los días
                java.time.LocalDate fechaSalida = cvista.getDchFechaSalida().getDate().toInstant()
                        .atZone(java.time.ZoneId.systemDefault()).toLocalDate();
                java.time.LocalDate fechaRegreso = cvista.getDchFechaRegreso().getDate().toInstant()
                        .atZone(java.time.ZoneId.systemDefault()).toLocalDate();
                
                // Valida que la fecha de retorno no coincida o sea previa a la de salida
                if (!fechaRegreso.isAfter(fechaSalida)) {
                    cvista.getDchFechaRegreso().setDate(null);
                    cvista.getTxtDiasAutomatico().setText("0");
                    return;
                }

                // Calcula el número de días transcurridos
                long dias = java.time.temporal.ChronoUnit.DAYS.between(fechaSalida, fechaRegreso);
                cvista.getTxtDiasAutomatico().setText(String.valueOf(dias));
            }
        }
    }

    //Guarda la cotizacion en la base de datos
    public void guardarEnBDD() {
        if (cvista.getDchFechaSalida().getDate() == null || cvista.getDchFechaRegreso().getDate() == null) {
            JOptionPane.showMessageDialog(cvista, "Seleccione las fechas de salida y regreso.");
            return;
        }
        if (cvista.getModeloTabla().getRowCount() == 0) {
            JOptionPane.showMessageDialog(cvista, "Debe agregar al menos una actividad.");
            return;
        }

        // Convertie y pasa fechas al modelo
        cmodelo.setFechaSalida(cvista.getDchFechaSalida().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setFechaRegreso(cvista.getDchFechaRegreso().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setFecha(LocalDate.now());

        try {
            cmodelo.setDias(Integer.parseInt(cvista.getTxtDiasAutomatico().getText()));
        } catch (NumberFormatException e) {
            cmodelo.setDias(0);
        }

        actualizarCalculosTotales();

        // Extrae las IDs correspondientes del cliente y destino seleccionados
        int idCliente = Integer.parseInt(lClientes.get(cvista.getCmbClientes().getSelectedIndex())[0]);
        int idDestino = Integer.parseInt(lDestinos.get(cvista.getCmbDestinos().getSelectedIndex())[0]);
        
        // Registra en MySQL usando el método guardar del modelo
        if (cmodelo.guardar(idCliente, idDestino, cvista.getCbxIVA().isSelected())) {
            JOptionPane.showMessageDialog(cvista, "¡Cotización guardada exitosamente!");
        } else {
            JOptionPane.showMessageDialog(cvista, "Error al guardar en la base de datos.");
        }
    }

    //Exportar la cotizacion a pdf
    public void exportarPDF() {
        if (cvista.getModeloTabla().getRowCount() == 0 || cvista.getDchFechaSalida().getDate() == null || cvista.getDchFechaRegreso().getDate() == null) {
            JOptionPane.showMessageDialog(cvista, "Complete las fechas y agregue actividades.");
            return;
        }

        cmodelo.setFechaSalida(cvista.getDchFechaSalida().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setFechaRegreso(cvista.getDchFechaRegreso().getDate().toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
        cmodelo.setDias(Integer.parseInt(cvista.getTxtDiasAutomatico().getText()));
        actualizarCalculosTotales();

        // Obtiene cadenas informativas para la cabecera del documento
        int pos = cvista.getCmbDestinos().getSelectedIndex();
        String cliente = cvista.getCmbClientes().getSelectedItem().toString();
        String destino = lDestinos.get(pos)[1]; // Nombre del destino
        String pais = lDestinos.get(pos)[2];    // País del destino

        // Invoca la clase auxiliar de generación de PDF
        GenerarPDF.generar(cmodelo, cliente, destino, pais);
    }

    // Método iniciar
    public void iniciar() {
        cvista.getCmbClientes().addActionListener(e -> autocompletarCliente());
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

        // Carga inicial de combos y configuraciones al arrancar la vista
        cargarClientesCombo();
        cargarDestinosCombo();
        cargarActividadesCombo(); //carga inicial de actividades
        cargarFechaActual();
        autocompletarDestino();

        cvista.setVisible(true);
    }

}
