/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.pck.ticosoft;

/**
 *
 * @author moyac
 */
public class Salary {
    
    private int Id;
    private int IdEmpleado;
    private int Anio;
    private int Mes;
    private double SalarioBruto;

    public Salary() {
    }

    public int getId() {
        return Id;
    }

    public int getIdEmpleado() {
        return IdEmpleado;
    }

    public int getAnio() {
        return Anio;
    }

    public int getMes() {
        return Mes;
    }

    public double getSalarioBruto() {
        return SalarioBruto;
    }

    public void setId(int _id) {
        this.Id = _id;
    }

    public void setIdEmpleado(int _idEmpleado) {
        this.IdEmpleado = _idEmpleado;
    }

    public void setAnio(int _anio) {
        this.Anio = _anio;
    }

    public void setMes(int _mes) {
        this.Mes = _mes;
    }

    public void setSalarioBruto(double _salarioBruto) {
        this.SalarioBruto = _salarioBruto;
    }
}
