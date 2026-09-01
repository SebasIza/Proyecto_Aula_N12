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

/**
 *
 * @author sebaa
 */
public class Destino {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    private int idDestino;
    private String nombre;
    private String pais;
    private String estado;

    public Destino() {
    }

    public Destino(int idDestino, String nombre, String pais, String estado) {
        this.idDestino = idDestino;
        this.nombre = nombre;
        this.pais = pais;
        this.estado = estado;
    }

    public int getIdDestino() {
        return idDestino;
    }

    public void setIdDestino(int idDestino) {
        this.idDestino = idDestino;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Destino{" + "idDestino=" + idDestino + ", nombre=" + nombre + ", pais=" + pais + '}';
    }

    //SP
    //MÉTODOS DE TRANSACCIONABILIDAD
    
    //insertar clientes
    public int insertarDestino() {
        int idGenerado = -1; // Guarda el ID que devolverá MySQL
        String sentenciaSQL = "{call sp_insertar_destinos(?, ?, ?)}";
        // USO DE TRY-WITH-RESOURCES: 
        // El CallableStatement se cerrará automáticamente al finalizar la ejecución.
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            // Envía el nombre y país del destino al SP       
            ejecutar.setString(1, nombre);
            ejecutar.setString(2, pais);

            // Indica que la posición 3 devolverá el ID generado
            ejecutar.registerOutParameter(3, Types.INTEGER);

            // Ejecuta la inserción
            ejecutar.execute();

            // Obtiene el nuevo ID
            idGenerado = ejecutar.getInt(3);

            if (idGenerado > -1) {
                System.out.println("Destino creado en la BDD");
            } else {
                System.out.println("El destino no se pudo crear. Verifique los datos ingresados.");
            }

        } catch (SQLException e) {
            System.out.println("Comuníquese con el Administrador para solicitar ayuda.");
            System.err.println("Error en el conector MySQL JDBC: " + e.getMessage());
        }

        return idGenerado; // Devuelve el nuevo ID (-1 si hubo error)

    }

    //obtener destinos
    public ArrayList<String[]> obtenerDestinos() {
        ArrayList<String[]> lregistros = new ArrayList<>(); // Crea la lista vacía
        String sentenciaSQL = "{call sp_consultar_destinos()}";

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery(); // Obtiene los datos

            while (res.next()) {// Recorre fila por fila
                String[] listaDestinos = new String[4];
                listaDestinos[0] = res.getInt("id_destino") + "";
                listaDestinos[1] = res.getString("nombre");
                listaDestinos[2] = res.getString("pais");
                listaDestinos[3] = res.getString("estado");
                lregistros.add(listaDestinos);// Guarda en la lista

            }

            ejecutar.close();
            return lregistros;// Devuelve la lista con todos los registros
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }

    //obtener destinos activos en el combobox
    public ArrayList<String[]> obtenerDestinosActivos() {
        ArrayList<String[]> lregistros = new ArrayList<>();// Crea la lista vacía
        String sentenciaSQL = "{call sp_consultar_destinos_activos()}";

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery();// Obtiene solo los destinos activos
            while (res.next()) {// Recorre fila por fila
                String[] listaDestinos = new String[4];
                listaDestinos[0] = res.getInt("id_destino") + "";
                listaDestinos[1] = res.getString("nombre");
                listaDestinos[2] = res.getString("pais");
                listaDestinos[3] = res.getString("estado");
                lregistros.add(listaDestinos);// Guarda en la lista
            }
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;// Devuelve solo destinos activos
    }
    
    
    //modificar destinos
    public boolean modificarDestino() {
        String sentenciaSQL = "{call sp_modificar_destinos(?, ?, ?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            // Envía el ID y los nuevos valores de nombre y país
            ejecutar.setInt(1, idDestino);
            ejecutar.setString(2, nombre);
            ejecutar.setString(3, pais);
            ejecutar.execute();// Aplica los cambios
            return true;// Retorna verdadero si no hubo fallas
        } catch (SQLException e) {
            System.out.println("Error al modificar cliente: " + e.getMessage());
            return false;// Retorna falso si falló
        }
    }
    
    //activar o inactivar
    public boolean cambiarEstadoD(String nuevoEstadoD) {
        String sentenciaSQL = "{call sp_cambiar_estado_destino(?, ?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ejecutar.setInt(1, idDestino);// ID del destino
            ejecutar.setString(2, nuevoEstadoD);// "Activo" o "Inactivo"
            ejecutar.execute();// Actualiza el estado
            return true;// Retorna verdadero si tuvo éxito
        } catch (SQLException e) {
            System.out.println("Error al cambiar estado: " + e.getMessage());
            return false;// Retorna falso si falló
        }
    }

}
