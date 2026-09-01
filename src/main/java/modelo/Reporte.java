/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 *
 * @author sebaa
 */
public class Reporte {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    private String fechaInicio;
    private String fechaFin;
    private int idCliente;
    private int idDestino;

    public Reporte() {
    }

    public Reporte(String fechaInicio, String fechaFin, int idCliente, int idDestino) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.idCliente = idCliente;
        this.idDestino = idDestino;
    }

    public ConexionBDD getConectar() {
        return conectar;
    }

    public void setConectar(ConexionBDD conectar) {
        this.conectar = conectar;
    }

    public Connection getConectado() {
        return conectado;
    }

    public void setConectado(Connection conectado) {
        this.conectado = conectado;
    }

    public PreparedStatement getEjecutar() {
        return ejecutar;
    }

    public void setEjecutar(PreparedStatement ejecutar) {
        this.ejecutar = ejecutar;
    }

    public ResultSet getResultado() {
        return resultado;
    }

    public void setResultado(ResultSet resultado) {
        this.resultado = resultado;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(int idDestino) {
        this.idDestino = idDestino;
    }

    @Override
    public String toString() {
        return "Reporte{" + "conectar=" + conectar + ", conectado=" + conectado + ", ejecutar=" + ejecutar + ", resultado=" + resultado + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", idCliente=" + idCliente + ", idDestino=" + idDestino + '}';
    }

    // Cargar combo de clientes para autocompletar
    public ArrayList<String[]> obtenerClientesCompletos() {
        ArrayList<String[]> lista = new ArrayList<>();
        try {
            CallableStatement cs = conectado.prepareCall("{call sp_consultar_clientes()}");
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                lista.add(new String[]{
                    String.valueOf(rs.getInt("id_persona")),
                    rs.getString("nombre"),
                    rs.getString("correo"),
                    rs.getString("telefono"),
                    rs.getString("cedula"),
                    rs.getString("direccion")
                });
            }
            rs.close();
            cs.close();
        } catch (SQLException e) {
            System.err.println("Error al obtener clientes: " + e.getMessage());
        }
        return lista;
    }

    // Cargar combo de destinos
    public ArrayList<String[]> obtenerDestinosCombo() {
        ArrayList<String[]> lista = new ArrayList<>();
        try {
            CallableStatement cs = conectado.prepareCall("{call sp_consultar_destinos()}");
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                lista.add(new String[]{
                    String.valueOf(rs.getInt("id_destino")),
                    rs.getString("nombre")
                });
            }
            rs.close();
            cs.close();
        } catch (SQLException e) {
            System.err.println("Error al obtener destinos: " + e.getMessage());
        }
        return lista;
    }

    // Consultar reporte usando los atributos privados de la clase
    public ArrayList<String[]> obtenerDatosReporte() {
        ArrayList<String[]> lista = new ArrayList<>();
        try {
            CallableStatement cs = conectado.prepareCall("{call sp_reporte_cotizaciones(?, ?, ?, ?)}");
            cs.setString(1, this.fechaInicio != null ? this.fechaInicio : "");
            cs.setString(2, this.fechaFin != null ? this.fechaFin : "");
            cs.setInt(3, this.idCliente);
            cs.setInt(4, this.idDestino);

            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                lista.add(new String[]{
                    rs.getString("cliente_nombre"), 
                    rs.getString("cedula"), 
                    rs.getString("destino_nombre"), 
                    String.valueOf(rs.getDouble("monto_total")) 
                });
            }
            rs.close();
            cs.close();
        } catch (SQLException e) {
            System.err.println("Error al consultar reporte: " + e.getMessage());
        }
        return lista;
    }

    // Generar la gráfica con JFreeChart
    public JFreeChart generarGrafico(ArrayList<String[]> datos) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (String[] fila : datos) {
            double total = Double.parseDouble(fila[3]); 
            String destino = fila[2];                    
            dataset.addValue(total, "Monto Total", destino);
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "Total Cotizado por Destino",
                "Destino",
                null, 
                dataset,
                org.jfree.chart.plot.PlotOrientation.VERTICAL,
                false, 
                true,
                false
        );

        org.jfree.chart.plot.CategoryPlot plot = chart.getCategoryPlot();
        org.jfree.chart.axis.NumberAxis rangeAxis = (org.jfree.chart.axis.NumberAxis) plot.getRangeAxis();
        rangeAxis.setAutoRangeIncludesZero(true);

        return chart;
    }
}
