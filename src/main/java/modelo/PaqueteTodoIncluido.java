/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class PaqueteTodoIncluido extends Paquete {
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

    @Override
    public double calcularTotal(double subtotalItinerario) { //0.20%
        return subtotalItinerario*porcentajeCobroExtra;
        //return subtotalItinerario + (subtotalItinerario * porcentajeCobroExtra);
    }

    
    
}
