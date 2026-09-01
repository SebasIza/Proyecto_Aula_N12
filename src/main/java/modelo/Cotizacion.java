/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sebaa
 */
public class Cotizacion {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    private int idCotizacion;
    private Cliente cliente;
    private Usuario usuario;
    private Destino destino;
    private Paquete paquete;
    private LocalDate fecha;
    private LocalDate fechaSalida;
    private LocalDate fechaRegreso;
    private int dias;
    private List<DetalleCotizacion> detalle;

    public Cotizacion() {
    }

    public Cotizacion(int idCotizacion, Cliente cliente, Usuario usuario, Destino destino,
            Paquete paquete, LocalDate fecha, LocalDate fechaSalida, LocalDate fechaRegreso, int dias, List<DetalleCotizacion> detalle) {
        this.idCotizacion = idCotizacion;
        this.cliente = cliente;
        this.usuario = usuario;
        this.destino = destino;
        this.paquete = paquete;
        this.fecha = fecha;
        this.fechaSalida = fechaSalida;
        this.fechaRegreso = fechaRegreso;
        this.dias = dias;
        this.detalle = detalle;
    }

    public int getIdCotizacion() {
        return idCotizacion;
    }

    public void setIdCotizacion(int idCotizacion) {
        this.idCotizacion = idCotizacion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Destino getDestino() {
        return destino;
    }

    public void setDestino(Destino destino) {
        this.destino = destino;
    }

    public Paquete getPaquete() {
        return paquete;
    }

    public void setPaquete(Paquete paquete) {
        this.paquete = paquete;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }

    public List<DetalleCotizacion> getDetalle() {
        return detalle;
    }

    public void setDetalle(List<DetalleCotizacion> detalle) {
        this.detalle = detalle;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public LocalDate getFechaRegreso() {
        return fechaRegreso;
    }

    public void setFechaRegreso(LocalDate fechaRegreso) {
        this.fechaRegreso = fechaRegreso;
    }

    @Override
    public String toString() {
        return "Cotizacion{" + "idCotizacion=" + idCotizacion + ", cliente=" + cliente + ", usuario=" + usuario + ", destino=" + destino + ", paquete=" + paquete + ", fecha=" + fecha + ", fechaSalida=" + fechaSalida + ", fechaRegreso=" + fechaRegreso + ", dias=" + dias + ", detalle=" + detalle + '}';
    }
    //Pide a la clase Cliente la lista de clientes activos
    public ArrayList<String[]> obtenerClientesActivos() {
        return new Cliente().obtenerClientesActivos();
    }
    // Pide a la clase Destino la lista de destinos activos
    public ArrayList<String[]> obtenerDestinosActivos() {
        return new Destino().obtenerDestinosActivos();
    }
    // Pide a la clase Actividad los tours/actividades de un destino
    public ArrayList<String[]> obtenerActividadesPorDestino(int idDestino) {
        return new Actividad().obtenerActividadesPorDestino(idDestino);
    }
    // Suma el subtotal de todas las actividades agregadas en la lista
    public double calcularSubtotal() {
        double subtotalGeneral = 0;
        for (DetalleCotizacion d : detalle) {
            subtotalGeneral += d.calcularSubtotalFila(); // Suma el valor de cada fila
        }
        return subtotalGeneral;
    }

    // Calcula el costo extra si hay un paquete asignado
    public double calcularExtraPaquete() {
        if (paquete != null) {
            return paquete.calcularExtra(calcularSubtotal());
        }
        return 0.0;
    }

    // Calcula el 15% de IVA sobre la suma del Subtotal + cobroExtra
    public double calcularIVA(boolean aplicaIVA) {
        if (aplicaIVA) {
            return (calcularSubtotal() + calcularExtraPaquete()) * 0.15;
        }
        return 0.0;
    }

    // Suma todo para obtener el Total Final (Subtotal + cobroExtra + IVA)
    public double calcularTotal(boolean aplicaIVA) {
        return calcularSubtotal() + calcularExtraPaquete() + calcularIVA(aplicaIVA);
    }

    //Guarda la cabecera de la cotización y devuelve el ID generado
    public int guardarCabecera(int idCliente, int idUsuario, int idDestino, int idPaquete, boolean aplicaIVA) {
        String sql = "{call sp_insertar_cotizacion(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        int idGenerado = 0;

        try {
            if (conectado == null || conectado.isClosed()) {
                conectado = conectar.conectar();
            }
            CallableStatement cst = conectado.prepareCall(sql);
            
            // Envía parámetros a MySQL
            cst.setInt(1, idCliente);
            cst.setInt(2, idUsuario);
            cst.setInt(3, idDestino);
            cst.setInt(4, idPaquete);
            cst.setDate(5, java.sql.Date.valueOf(this.fecha != null ? this.fecha : LocalDate.now()));
            cst.setDate(6, this.fechaSalida != null ? java.sql.Date.valueOf(this.fechaSalida) : null);
            cst.setDate(7, this.fechaRegreso != null ? java.sql.Date.valueOf(this.fechaRegreso) : null);
            cst.setInt(8, this.dias);
            cst.setDouble(9, calcularSubtotal());
            cst.setDouble(10, calcularExtraPaquete());
            cst.setDouble(11, calcularIVA(aplicaIVA));
            cst.setDouble(12, calcularTotal(aplicaIVA));

            // Indica que el parámetro 13 devolverá el ID
            cst.registerOutParameter(13, java.sql.Types.INTEGER);

            cst.execute();
            idGenerado = cst.getInt(13);// Guarda la ID generada
            cst.close();

        } catch (SQLException e) {
            System.err.println("Error al guardar cabecera: " + e.getMessage());
        }

        return idGenerado;// Devuelve el nuevo ID
    }

    //Guarda la lista de actividades asociándolas al ID de la cotización
    public boolean guardarDetalles(int idCotizacion) {
        String sql = "{call sp_insertar_detalle_cotizacion(?, ?, ?, ?, ?, ?)}";

        try (CallableStatement cs = conectado.prepareCall(sql)) {
            for (DetalleCotizacion d : this.detalle) {// Recorre cada actividad guardada
                cs.setInt(1, idCotizacion);
                cs.setInt(2, d.getActividad() != null ? d.getActividad().getIdActividad() : 1);
                cs.setInt(3, d.getDia());
                cs.setInt(4, d.getCantidadPersona());
                cs.setDouble(5, d.getPrecioUnitario());
                cs.setDouble(6, d.calcularSubtotalFila());
                cs.executeUpdate();// Inserta la actividad en la BDD
            }
            return true;// Exitoso
        } catch (SQLException e) {
            System.err.println("Error al guardar detalles: " + e.getMessage());
            return false;// Falló
        }
    }

    //Coordina el guardado completo (primero la cabecera, luego los detalles)
    public boolean guardar(int idCliente, int idDestino, boolean aplicaIVA) {
        int idUsuario = 1;// Usuario por defecto
        int idPaquete = 1;// Paquete por defecto
        
        //Guarda la cabecera y obtiene su ID
        int idGenerado = guardarCabecera(idCliente, idUsuario, idDestino, idPaquete, aplicaIVA);
        
        // Si se guardó la cabecera, guarda los detalles usando ese ID
        if (idGenerado > 0) {
            this.idCotizacion = idGenerado;
            return guardarDetalles(idGenerado);
        }
        return false;
    }

}
