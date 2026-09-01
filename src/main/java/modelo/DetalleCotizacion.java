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

/**
 *
 * @author sebaa
 */
public class DetalleCotizacion {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    private int idDetalle;
    private int dia;
    private int cantidadPersona;
    private double precioUnitario;
    private double subtotalFila;
    private Actividad actividad;

    public DetalleCotizacion() {
    }

    public DetalleCotizacion(int idDetalle, int dia, int cantidadPersona, double precioUnitario, double subtotalFila, Actividad actividad) {
        this.idDetalle = idDetalle;
        this.dia = dia;
        this.cantidadPersona = cantidadPersona;
        this.precioUnitario = precioUnitario;
        this.subtotalFila = subtotalFila;
        this.actividad = actividad;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getCantidadPersona() {
        return cantidadPersona;
    }

    public void setCantidadPersona(int cantidadPersona) {
        this.cantidadPersona = cantidadPersona;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getSubtotalFila() {
        return subtotalFila;
    }

    public void setSubtotalFila(double subtotalFial) {
        this.subtotalFila = subtotalFial;
    }

    public Actividad getActividad() {
        return actividad;
    }

    public void setActividad(Actividad actividad) {
        this.actividad = actividad;
    }

    @Override
    public String toString() {
        return "DetalleCotizacion{" + "idDetalle=" + idDetalle + ", dia=" + dia + ", cantidadPersona=" + cantidadPersona + ", precioUnitario=" + precioUnitario + ", subtotalFila=" + subtotalFila + ", actividad=" + actividad + '}';
    }

    //
    public double calcularSubtotalFila() {
        // Multiplica la cantidad de personas por el precio unitario
        this.subtotalFila = this.cantidadPersona * this.precioUnitario;
        // Devuelve el resultado calculado para esta actividad
        return this.subtotalFila;
    }


}
