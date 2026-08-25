/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author sebaa
 */
public class Actividad {
    private int idActividad;
    private String nombreAct;
    private String tipoServicio;
    private String proveedor;
    private double precioUnit;

    public Actividad() {
    }

    public Actividad(int idActividad, String nombreAct, String tipoServicio, String proveedor, double precioUnit) {
        this.idActividad = idActividad;
        this.nombreAct = nombreAct;
        this.tipoServicio = tipoServicio;
        this.proveedor = proveedor;
        this.precioUnit = precioUnit;
    }

    public int getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(int idActividad) {
        this.idActividad = idActividad;
    }

    public String getNombreAct() {
        return nombreAct;
    }

    public void setNombreAct(String nombreAct) {
        this.nombreAct = nombreAct;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public double getPrecioUnit() {
        return precioUnit;
    }

    public void setPrecioUnit(double precioUnit) {
        this.precioUnit = precioUnit;
    }

    @Override
    public String toString() {
        return "Actividad{" + "idActividad=" + idActividad + ", nombreAct=" + nombreAct + ", tipoServicio=" + tipoServicio + ", proveedor=" + proveedor + ", precioUnit=" + precioUnit + '}';
    }
    
    
}
