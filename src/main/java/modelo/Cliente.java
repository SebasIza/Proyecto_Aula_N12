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
import java.sql.Types;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author sebaa
 */
public class Cliente extends Persona {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    public Cliente() {
    }

    public Cliente(int idPersona, String nombre, String email, String telefono, String cedula, String direccion, String estado) {
        super(idPersona, nombre, email, telefono, cedula, direccion, estado);

    }

    //SP
    //MÉTODOS DE TRANSACCIONABILIDAD
    public int insertarClientes() {
        int idGenerado = -1;// Guarda el ID que asignará MySQL
        String sentenciaSQL = "{call sp_insertar_clientes(?, ?, ?, ?, ?, ?)}";
        
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            // Envia los datos ingresados al procedimiento de MySQL         
            ejecutar.setString(1, this.getCedula());
            ejecutar.setString(2, this.getNombre());
            ejecutar.setString(3, this.getEmail());
            ejecutar.setString(4, this.getTelefono());
            ejecutar.setString(5, this.getDireccion());

            // Indica que la posición 6 devolverá el ID generado
            ejecutar.registerOutParameter(6, Types.INTEGER);

            // Ejecuta la inserción en la BDD
            ejecutar.execute();

            // Recupera el nuevo ID
            idGenerado = ejecutar.getInt(6);

            if (idGenerado > -1) {
                System.out.println("Cliente creado en la BDD");
            } else {
                System.out.println("El cliente no se pudo crear. Verifique los datos ingresados.");
            }

        } catch (SQLException e) {
            System.out.println("Comuníquese con el Administrador para solicitar ayuda.");
            System.err.println("Error en el conector MySQL JDBC: " + e.getMessage());
        }

        return idGenerado;// Devuelve el nuevo ID (-1 si falló)

    }

    //Obtener Clientes
    public ArrayList<String[]> obtenerClientes() {
        ArrayList<String[]> lregistros = new ArrayList<>(); // Crea la lista vacía
        String sentenciaSQL = "{call sp_consultar_clientes()}";

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery(); // Trae los registros

            while (res.next()) { // Lee fila por fila
                String[] listaClientes = new String[7];
                listaClientes[0] = res.getInt("id_persona") + "";
                listaClientes[1] = res.getString("nombre");
                listaClientes[2] = res.getString("correo");
                listaClientes[3] = res.getString("telefono");
                listaClientes[4] = res.getString("cedula");
                listaClientes[5] = res.getString("direccion");
                listaClientes[6] = res.getString("estado");
                lregistros.add(listaClientes);// Guarda en la lista

            }

            ejecutar.close();
            return lregistros; // Devuelve la lista cargada
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }

    // Llenar JComboBox en cotizacion
    public ArrayList<String[]> obtenerClientesActivos() {
        ArrayList<String[]> lregistros = new ArrayList<>();// Crea la lista vacía
        String sentenciaSQL = "{call sp_consultar_clientes_activos()}";// Consulta a MySQL

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery();// Trae los clientes activos
            while (res.next()) {// Lee fila por fila
                String[] listaClientes = new String[7];
                listaClientes[0] = res.getInt("id_cliente") + "";
                listaClientes[1] = res.getString("nombre");
                listaClientes[2] = res.getString("correo");
                listaClientes[3] = res.getString("telefono");
                listaClientes[4] = res.getString("cedula");
                listaClientes[5] = res.getString("direccion");
                listaClientes[6] = res.getString("estado");
                lregistros.add(listaClientes);
            }
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;// Devuelve solo activos
    }

    //Modificar cliente
    public boolean modificarCliente() {
        String sentenciaSQL = "{call sp_modificar_cliente(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            // Asigna los nuevos datos editados
            ejecutar.setInt(1, this.getIdPersona());
            ejecutar.setString(2, this.getNombre());
            ejecutar.setString(3, this.getEmail());
            ejecutar.setString(4, this.getTelefono());
            ejecutar.setString(5, this.getCedula());
            ejecutar.setString(6, this.getDireccion());
            ejecutar.execute();// Aplica los cambios
            return true;// Exitoso
        } catch (SQLException e) {
            System.out.println("Error al modificar cliente: " + e.getMessage());
            return false;// Falló
        }
    }

    //Activo o Inactivo
    public boolean cambiarEstado(String nuevoEstado) {
        String sentenciaSQL = "{call sp_cambiar_estado_cliente(?, ?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ejecutar.setInt(1, this.getIdPersona());// ID del cliente
            ejecutar.setString(2, nuevoEstado);// "Activo" o "Inactivo"
            ejecutar.execute();// Actualiza el estado
            return true;// Exitoso
        } catch (SQLException e) {
            System.out.println("Error al cambiar estado: " + e.getMessage());
            return false;// Falló
        }
    }


}
