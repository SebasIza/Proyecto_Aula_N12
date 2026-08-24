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
public class Cliente {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    private int id;
    private String nombre;
    private String email;
    private String telefono;
    private String cedula;
    private String direccion;
    private String estado;

    public Cliente() {
    }

    public Cliente(int id, String nombre, String email, String telefono, String cedula, String direccion, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.cedula = cedula;
        this.direccion = direccion;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Cliente{" + "conectar=" + conectar + ", conectado=" + conectado + ", ejecutar=" + ejecutar + ", resultado=" + resultado + ", id=" + id + ", nombre=" + nombre + ", email=" + email + ", telefono=" + telefono + ", cedula=" + cedula + ", direccion=" + direccion + ", estado=" + estado + '}';
    }

    //SP
    //MÉTODOS DE TRANSACCIONABILIDAD
    public int insertarClientes() {
        int idGenerado = -1;
        String sentenciaSQL = "{call sp_insertar_clientes(?, ?, ?, ?, ?, ?)}";
        // USO DE TRY-WITH-RESOURCES: 
        // El CallableStatement se cerrará automáticamente al finalizar la ejecución.
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            // 1. Mapeo de parámetros de entrada (IN)          
            ejecutar.setString(1, cedula);
            ejecutar.setString(2, nombre);
            ejecutar.setString(3, email);
            ejecutar.setString(4, telefono);
            ejecutar.setString(5, direccion);

            // 2. Parámetro de salida (OUT idCliente)
            ejecutar.registerOutParameter(6, Types.INTEGER);

            // 3. Ejecutar el Stored Procedure
            ejecutar.execute();

            // 4. Recuperar la Primary Key recién insertada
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

        return idGenerado;

    }

    public ArrayList<String[]> obtenerClientes() {
        ArrayList<String[]> lregistros = new ArrayList<>();
        String sentenciaSQL = "{call sp_consultar_clientes()}";

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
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

            ejecutar.close();
            //conectado.close();
            return lregistros;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }

    public boolean modificarCliente() {
        String sentenciaSQL = "{call sp_modificar_cliente(?, ?, ?, ?, ?, ?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ejecutar.setInt(1, id);
            ejecutar.setString(2, nombre);
            ejecutar.setString(3, email);
            ejecutar.setString(4, telefono);
            ejecutar.setString(5, cedula);
            ejecutar.setString(6, direccion);
            ejecutar.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al modificar cliente: " + e.getMessage());
            return false;
        }
    }

    public boolean cambiarEstado(String nuevoEstado) {
        String sentenciaSQL = "{call sp_cambiar_estado_cliente(?, ?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ejecutar.setInt(1, id);
            ejecutar.setString(2, nuevoEstado);
            ejecutar.execute();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al cambiar estado: " + e.getMessage());
            return false;
        }
    }

}
