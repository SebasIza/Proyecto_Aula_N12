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

    public ArrayList<String[]> obtenerClientes() {
        ArrayList<String[]> lregistros = new ArrayList<>();
        String sentenciaSQL = "{call sp_consultar_clientes()}";

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] listaClientes = new String[7];
                listaClientes[0] = res.getInt("id_cliente") + "";
                listaClientes[1] = res.getString("nombre");
                listaClientes[2] = res.getString("correo");
                listaClientes[3] = res.getString("telefono");
                listaClientes[4] = res.getString("cedula");
                listaClientes[5] = res.getString("direccion");
                listaClientes[6] = res.getString("estado");
                lregistros.add(listaClientes);
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar clientes: " + e);
        }
        return lregistros;
    }

    // Obtener lista de destinos para el combo
    public ArrayList<String[]> obtenerDestinos() {
        ArrayList<String[]> lista = new ArrayList<>();
        String sql = "{call sp_consultar_destinos()}";

        try (CallableStatement ejecutar = conectado.prepareCall(sql); ResultSet res = ejecutar.executeQuery()) {

            while (res.next()) {
                String[] registro = new String[2];
                registro[0] = res.getInt(1) + "";    // Columna 1: id_destino
                registro[1] = res.getString(2);       // Columna 2: nombre
                lista.add(registro);
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar destinos: " + e.getMessage());
        }
        return lista;
    }

    // Obtener actividades filtradas por ID de destino
    public ArrayList<String[]> obtenerActividadesPorDestino(int idDestino) {
    ArrayList<String[]> lista = new ArrayList<>();
    String sql = "{call sp_consultar_actividades_por_destino(?)}";

    try (CallableStatement ejecutar = conectado.prepareCall(sql)) {
        ejecutar.setInt(1, idDestino);
        try (ResultSet res = ejecutar.executeQuery()) {
            while (res.next()) {
                String[] registro = new String[3];
                registro[0] = res.getInt(1) + "";    // Columna 1: id_actividad
                registro[1] = res.getString(2);       // Columna 2: nombre
                registro[2] = res.getDouble(3) + "";  // Columna 3: precio
                lista.add(registro);
            }
        }
    } catch (SQLException e) {
        System.err.println("Error al consultar actividades: " + e.getMessage());
    }
    return lista;
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        if (detalle != null) {
            for (DetalleCotizacion item : detalle) {
                subtotal += item.getSubtotalFila();
            }
        }
        return subtotal;
    }

    public double calcularIVA(boolean aplicaIVA) {
        if (aplicaIVA) {
            return calcularSubtotal() * 0.15; // 15% IVA
        }
        return 0.0;
    }

    public double calcularGanancia() {
        return calcularSubtotal() * 0.10; // Margen de ganancia de la agencia
    }

    public double calcularTotal(boolean aplicaIVA) {
        double totalBase = calcularSubtotal() + calcularIVA(aplicaIVA) + calcularGanancia();
        if (paquete != null) {
            return paquete.calcularTotal(totalBase);
        }
        return totalBase;
    }

}
