/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class PaqueteEconomico extends Paquete {

    public PaqueteEconomico() {
    }
    
    
    // Calcula el valor extra del paquete económico
    @Override
    public double calcularExtra(double subtotal) {
        return subtotal * 0.10; //recargo del 10%
    }
    
}
