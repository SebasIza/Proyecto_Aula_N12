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
public class Usuario extends Persona {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    private int idUsuario;
    private String username;
    private String password;
    private String rol;

    public Usuario() {
    }

    public Usuario(int idUsuario, String username, String password, String rol) {
        super(idUsuario, rol, rol, rol, rol, rol, rol);
        this.idUsuario = idUsuario;
        this.username = username;
        this.password = password;
        this.rol = rol;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Usuario{" + "idUsuario=" + idUsuario + ", username=" + username + ", password=" + password + ", rol=" + rol + '}';
    }

    public int comprobarCredencialesSp() {
        String sql = "{CALL sp_validar_usuario(?, ?)}";
        try {
            // Verifica que la conexión a MySQL esté activa
            if (conectado == null || conectado.isClosed()) {
                conectado = conectar.conectar();
            }

            CallableStatement cs = conectado.prepareCall(sql);
            cs.setString(1, this.username);// Envía el usuario ingresado
            cs.setString(2, this.password);// Envía la contraseña ingresada

            resultado = cs.executeQuery();// Ejecuta la validación
            //Si MySQL devuelve un registro, el usuario y contraseña son correctos
            if (resultado.next()) {
                this.idUsuario = resultado.getInt("id_usuario");// Guarda la ID del usuario
                this.rol = resultado.getString("rol");// Guarda el rol asignado
                return 1; // Credenciales correctas
            }
        } catch (SQLException e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }
        return 0; // Credenciales incorrectas
    }

}
