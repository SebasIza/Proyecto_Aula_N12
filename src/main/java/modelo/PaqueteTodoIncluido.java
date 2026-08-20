/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ConexionBDD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author sebaa
 */
public class PaqueteTodoIncluido extends Paquete {
    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;
    
    private double porcentajeCobroExtra;

    public PaqueteTodoIncluido() {
    }

    public PaqueteTodoIncluido(double porcentajeCobroExtra) {
        this.porcentajeCobroExtra = porcentajeCobroExtra;
    }

    public double getPorcentajeCobroExtra() {
        return porcentajeCobroExtra;
    }

    public void setPorcentajeCobroExtra(double porcentajeCobroExtra) {
        this.porcentajeCobroExtra = porcentajeCobroExtra;
    }
    
    //Metodo de Regla de Negocio
    @Override
    public double calcularTotal(double subtotalItinerario) { //0.20%
        return subtotalItinerario*porcentajeCobroExtra;
        //return subtotalItinerario + (subtotalItinerario * porcentajeCobroExtra);
    }

    
    
    
    
    
}
