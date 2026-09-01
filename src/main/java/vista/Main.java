/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.ClienteControlador;
import controlador.ConexionBDD;
import controlador.CotizacionControlador;
import controlador.DestinoControlador;
import controlador.MenuControlador;
import controlador.ReporteControlador;
import controlador.UsuarioControlador;
import modelo.Cliente;
import modelo.Cotizacion;
import modelo.Destino;
import modelo.Reporte;
import modelo.Usuario;

/**
 *
 * @author sebaa
 */
public class Main {

    public static void main(String[] args) {
        ConexionBDD c = new ConexionBDD();
        c.conectar();

//        Cliente mod = new Cliente();
//        ClienteVista view = new ClienteVista();
//        ClienteControlador control = new ClienteControlador(mod, view);
//        control.iniciar();

//        Destino mod = new Destino();
//        DestinoVista view = new DestinoVista();
//        DestinoControlador control = new DestinoControlador(mod, view);
//        control.iniciar();


//        Cotizacion cmodelo = new Cotizacion();
//        CotizacionVista cvista = new CotizacionVista();
//        CotizacionControlador control = new CotizacionControlador(cmodelo, cvista);
//        control.iniciar();


//        MenuVista m = new MenuVista();
//        MenuControlador mc = new MenuControlador(m);
//        mc.iniciar();
          

//        InicioSesion vLogin = new InicioSesion();
//        Usuario mUsuario = new Usuario();
//        UsuarioControlador uc = new UsuarioControlador(vLogin, mUsuario);
//        uc.iniciar();



        Reporte rmodelo = new Reporte();
        ReporteVista rvista = new ReporteVista();
        ReporteControlador rcontrolador = new ReporteControlador(rmodelo, rvista);
        rcontrolador.iniciar();
    
            
    }
}
