/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.pck.ticosoft;

/**
 *
 * @author moyac
 */
public class Employee {
    
    private int Id;
    private String Cedula;
    private String Nombre;
    private String Apellido;
    private String FechaIngreso;
    private String Estado;

    public Employee() {
    }

    public int getId() {
        return Id;
    }

    public String getCedula() {
        return Cedula;
    }

    public String getNombre() {
        return Nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public String getFechaIngreso() {
        return FechaIngreso;
    }

    public String getEstado() {
        return Estado;
    }

    public void setId(int _id) {
        this.Id = _id;
    }

    public void setCedula(String _cedula) {
        this.Cedula = _cedula;
    }

    public void setNombre(String _nombre) {
        this.Nombre = _nombre;
    }

    public void setApellido(String _apellido) {
        this.Apellido = _apellido;
    }

    public void setFechaIngreso(String _fechaIngreso) {
        this.FechaIngreso = _fechaIngreso;
    }

    public void setEstado(String _estado) {
        this.Estado = _estado;
    }
}
