/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import javax.swing.JOptionPane;
import modelo.Cotizacion;
import modelo.Usuario;
import vista.CotizacionVista;
import vista.InicioSesion;
import vista.MenuVista;

/**
 *
 * @author sebaa
 */
public class UsuarioControlador {

    private InicioSesion vista;
    private Usuario modelo;

    public UsuarioControlador() {
    }

    public UsuarioControlador(InicioSesion vista, Usuario modelo) {
        this.vista = vista;
        this.modelo = modelo;
    }

    private void acceder() {
        String user = vista.getTxtUsuario(); // Recupera el usuario ingresado
        String clave = vista.getPswClave();// Recupera la contraseña ingresada

        if (!user.isEmpty() && !clave.isEmpty()) {// Valida campos requeridos
            modelo.setUsername(user);
            modelo.setPassword(clave);
            
            // Ejecuta el procedimiento almacenado para validar las credenciales en MySQL
            int estado = modelo.comprobarCredencialesSp();

            if (estado == 1) {// Credenciales válidas
                String rol = modelo.getRol();

                if ("Agente de viajes".equalsIgnoreCase(rol)) {
                    // Redirección directa al módulo de Cotizaciones para el Agente
                    CotizacionVista cv = new CotizacionVista();
                    Cotizacion cm = new Cotizacion();
                    CotizacionControlador cc = new CotizacionControlador(cm, cv);
                    cc.iniciar();
                } else if ("Administrador".equalsIgnoreCase(rol)) {
                    // Redirección al Menú Principal de gestión para el Administrador
                    MenuVista mv = new MenuVista();
                    MenuControlador mc = new MenuControlador(mv);
                    mc.iniciar();
                } else {
                    JOptionPane.showMessageDialog(null, "Usuario no reconocido");
                    return; // Cancela y mantiene el login abierto
                }

                // Se cierra la ventana de login solo si el ingreso fue exitoso
                vista.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Credenciales incorrectas");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Por favor complete todos los campos");
        }
    }

    public void iniciar() {
        vista.getBtnIniciarSesion().addActionListener(e -> acceder());
        vista.setVisible(true);
        vista.setLocationRelativeTo(null);// Centra la interfaz en pantalla
    }
}
