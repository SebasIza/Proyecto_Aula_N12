/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public abstract class Paquete {
    
    
    
    
    private int id;
    private String nombreP;

    public Paquete() {
    }

    public Paquete(int id, String nombreP) {
        this.id = id;
        this.nombreP = nombreP;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreP() {
        return nombreP;
    }

    public void setNombreP(String nombreP) {
        this.nombreP = nombreP;
    }
    
    public abstract double calcularTotal(double subtotalItinerario);
    
    
}
