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
    private int dias;
    private List<DetalleCotizacion> detalle;

    public Cotizacion() {
    }

    public Cotizacion(int idCotizacion, Cliente cliente, Usuario usuario, Destino destino, Paquete paquete, LocalDate fecha, int dias, List<DetalleCotizacion> detalle) {
        this.idCotizacion = idCotizacion;
        this.cliente = cliente;
        this.usuario = usuario;
        this.destino = destino;
        this.paquete = paquete;
        this.fecha = fecha;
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

    @Override
    public String toString() {
        return "Cotizacion{" + "idCotizacion=" + idCotizacion + ", cliente=" + cliente + ", usuario=" + usuario + ", destino=" + destino + ", paquete=" + paquete + ", fecha=" + fecha + ", dias=" + dias + ", detalle=" + detalle + '}';
    }

    public ArrayList<String[]> obtenerClientesActivos() {
        return new Cliente().obtenerClientesActivos();
    }

    public ArrayList<String[]> obtenerDestinosActivos() {
        return new Destino().obtenerDestinosActivos();
    }

    public ArrayList<String[]> obtenerActividadesPorDestino(int idDestino) {
        return new Actividad().obtenerActividadesPorDestino(idDestino);
    }

    public double calcularSubtotal() {
        double subtotalGeneral = 0;
        for (DetalleCotizacion d : detalle) {
            subtotalGeneral += d.calcularSubtotalFila(); // Invoca el método de cada fila
        }
        return subtotalGeneral;
    }

    //Cobro extra del Paquete 
    public double calcularExtraPaquete() {
        if (paquete != null) {
            return paquete.calcularExtra(calcularSubtotal());
        }
        return 0.0;
    }

    //IVA (15% sobre Subtotal + Cobro Extra)
    public double calcularIVA(boolean aplicaIVA) {
        if (aplicaIVA) {
            return (calcularSubtotal() + calcularExtraPaquete()) * 0.15;
        }
        return 0.0;
    }

    //Total Final a Pagar
    public double calcularTotal(boolean aplicaIVA) {
        return calcularSubtotal() + calcularExtraPaquete() + calcularIVA(aplicaIVA);
    }

    // Guarda únicamente la cabecera y retorna el ID generado
    public int guardarCabecera(int idCliente, int idUsuario, int idDestino, int idPaquete, boolean aplicaIVA) {
        String sql = "{call sp_insertar_cotizacion(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        int idGenerado = 0;

        try {
            if (conectado == null || conectado.isClosed()) {
                conectado = conectar.conectar();
            }
            CallableStatement cst = conectado.prepareCall(sql);

            // 1. Asignar parámetros de entrada (IN)
            cst.setInt(1, idCliente);
            cst.setInt(2, idUsuario);
            cst.setInt(3, idDestino);
            cst.setInt(4, idPaquete);
            cst.setDate(5, java.sql.Date.valueOf(this.fecha != null ? this.fecha : LocalDate.now()));
            cst.setInt(6, this.dias);
            cst.setDouble(7, calcularSubtotal());
            cst.setDouble(8, calcularExtraPaquete());
            cst.setDouble(9, calcularIVA(aplicaIVA));
            cst.setDouble(10, calcularTotal(aplicaIVA));

            // 2. Registrar el parámetro de salida (OUT) en la posición 11
            cst.registerOutParameter(11, java.sql.Types.INTEGER);

            // 3. Ejecutar
            cst.execute();

            // 4. Leer el ID generado
            idGenerado = cst.getInt(11);
            cst.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar cabecera: " + e.getMessage());
        }

        return idGenerado;
    }

    //Guarda la lista de detalles usando el ID obtenido
    public boolean guardarDetalles(int idCotizacion) {
        String sql = "{call sp_insertar_detalle_cotizacion(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement cs = conectado.prepareCall(sql)) {
            for (DetalleCotizacion d : detalle) {
                cs.setInt(1, idCotizacion);
                cs.setInt(2, d.getActividad() != null ? d.getActividad().getIdActividad() : 1);
                cs.setInt(3, d.getDia());
                cs.setInt(4, d.getCantidadPersona());
                cs.setDouble(5, d.getPrecioUnitario());
                cs.setDouble(6, d.calcularSubtotalFila());
                cs.executeUpdate();
            }
            return true;
        } catch (SQLException e) {
            System.err.println("Error al guardar detalles: " + e.getMessage());
            return false;
        }
    }

    public boolean guardar(int idCliente, int idDestino, boolean aplicaIVA) {
        // IDs por defecto para pruebas (deben existir en las tablas usuarios y paquetes)
        int idUsuario = 1;
        int idPaquete = 1;

        int idCotizacion = guardarCabecera(idCliente, idUsuario, idDestino, idPaquete, aplicaIVA);

        // Si la cabecera se guardó correctamente (ID > 0), guarda sus detalles
        if (idCotizacion > 0) {
            return guardarDetalles(idCotizacion);
        }
        return false;
    }

}
