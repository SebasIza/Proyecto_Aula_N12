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

/**
 *
 * @author sebaa
 */
public class Actividad {
    
    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;
    
    private int idActividad;
    private String nombreAct;
    private String tipoServicio;
    private String proveedor;
    private double precioUnit;

    public Actividad() {
    }

    public Actividad(int idActividad, String nombreAct, String tipoServicio, String proveedor, double precioUnit) {
        this.idActividad = idActividad;
        this.nombreAct = nombreAct;
        this.tipoServicio = tipoServicio;
        this.proveedor = proveedor;
        this.precioUnit = precioUnit;
    }

    public int getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(int idActividad) {
        this.idActividad = idActividad;
    }

    public String getNombreAct() {
        return nombreAct;
    }

    public void setNombreAct(String nombreAct) {
        this.nombreAct = nombreAct;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public double getPrecioUnit() {
        return precioUnit;
    }

    public void setPrecioUnit(double precioUnit) {
        this.precioUnit = precioUnit;
    }

    @Override
    public String toString() {
        return "Actividad{" + "idActividad=" + idActividad + ", nombreAct=" + nombreAct + ", tipoServicio=" + tipoServicio + ", proveedor=" + proveedor + ", precioUnit=" + precioUnit + '}';
    }
    
    //Obtener actividades por destino
    
    public ArrayList<String[]> obtenerActividadesPorDestino(int idDestino) {
        ArrayList<String[]> lista = new ArrayList<>();// Crea la lista vacía
        String sql = "{call sp_consultar_actividades_por_destino(?)}";

        try (CallableStatement ejecutar = conectado.prepareCall(sql)) {
            ejecutar.setInt(1, idDestino);// Pasa el ID del destino
            try (ResultSet res = ejecutar.executeQuery()) { // Trae los datos de la base de datos
                while (res.next()) {// Lee fila por fila
                    String[] registro = new String[4];
                    registro[0] = res.getInt(1) + "";     //id actividad
                    registro[1] = res.getString(2);       //nombre actividad
                    registro[2] = res.getString(3);       //proveedor
                    registro[3] = res.getDouble(4) + "";  //precio unitario
                    lista.add(registro); // Guarda en la lista
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar actividades por destino: " + e.getMessage());
        }
        return lista; // Devuelve la lista llena
    }
    
    
    
    
    
}
