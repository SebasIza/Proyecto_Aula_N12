/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ConexionBDD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author sebaa
 */
public class Persona {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    private int idPersona;
    private String nombre;
    private String email;
    private String telefono;
    private String cedula;
    private String direccion;
    private String estado;

    public Persona() {
    }

    public Persona(int idPersona, String nombre, String email, String telefono, String cedula, String direccion, String estado) {

        this.idPersona = idPersona;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.cedula = cedula;
        this.direccion = direccion;
        this.estado = estado;
    }

    public int getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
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
        return "Persona{" + "conectar=" + conectar + ", conectado=" + conectado + ", ejecutar=" + ejecutar + ", resultado=" + resultado + ", idPersona=" + idPersona + ", nombre=" + nombre + ", email=" + email + ", telefono=" + telefono + ", cedula=" + cedula + ", direccion=" + direccion + ", estado=" + estado + '}';
    }

    // Método heredable para cualquier clase que extienda de Persona
    public String validarCedula(String cedula) {
        //Verifica que tenga exactamente 10 dígitos y solo contenga números
        if (cedula.length() != 10 || !cedula.matches("[0-9]+")) {
            return "La cédula debe tener 10 dígitos numéricos.";
        }
        //Comprueba que los 2 primeros dígitos correspondan a una provincia (1 al 24, o 30)
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if (!(provincia >= 1 && provincia <= 24) && provincia != 30) {
            return "La cédula ingresada no es válida.";
        }
        //Valida que el tercer dígito sea menor a 6 (personas naturales)
        int tercerDigito = Character.getNumericValue(cedula.charAt(2));
        if (tercerDigito >= 6) {
            return "La cédula ingresada no es válida.";
        }
        //Aplica la multiplicación por coeficientes (2, 1, 2, 1...) a los primeros 9 dígitos
        int[] coeficientes = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        int suma = 0;
        for (int i = 0; i < 9; i++) {
            int valor = Character.getNumericValue(cedula.charAt(i)) * coeficientes[i];
            if (valor >= 10) {
                valor -= 9;//// Si el resultado es mayor o igual a 10, se le resta 9
            }
            suma += valor;
        }
        
        //Calcula el dígito verificador con el módulo 10
        int digitoVerificador = 10 - (suma % 10);
        if (digitoVerificador == 10) {
            digitoVerificador = 0;
        }
        
        //Compara el dígito calculado con el último número de la cédula
        if (digitoVerificador != Character.getNumericValue(cedula.charAt(9))) {
            return "La cédula ingresada no es válida.";
        }

        return "Cédula válida.";
    }

}
