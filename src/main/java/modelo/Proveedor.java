/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class Proveedor {
    private int idProveedor;
    private String nombre;
    private String direcccion;
    private String telefono;

    public Proveedor() {
    }

    public Proveedor(int idProveedor, String nombre, String direcccion, String telefono) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.direcccion = direcccion;
        this.telefono = telefono;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDirecccion() {
        return direcccion;
    }

    public void setDirecccion(String direcccion) {
        this.direcccion = direcccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Proveedor{" + "idProveedor=" + idProveedor + ", nombre=" + nombre + ", direcccion=" + direcccion + ", telefono=" + telefono + '}';
    }
    
    
    
    
    
    
    
}
