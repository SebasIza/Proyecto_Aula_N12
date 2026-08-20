/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ClienteControlador;
import controlador.ConexionBDD;
import modelo.Cliente;

/**
 *
 * @author sebaa
 */
public class Main {
    public static void main(String[] args) {
        ConexionBDD c=new ConexionBDD();
        c.conectar();
        
        Cliente mod = new Cliente();
        ClienteVista view = new ClienteVista();
        ClienteControlador control = new ClienteControlador(mod, view);
        control.iniciar();
    }
}
