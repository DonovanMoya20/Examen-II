/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.pck.ticosoft;

import java.util.List;
/**
 *
 * @author moyac
 */
public class AguinaldoResult {
    
    private Employee Empleado;
    private List<Salary> Salarios;
    private double Aguinaldo;
    private int Anio;

    public AguinaldoResult() {
    }

    public Employee getEmpleado() {
        return Empleado;
    }

    public List<Salary> getSalarios() {
        return Salarios;
    }

    public double getAguinaldo() {
        return Aguinaldo;
    }

    public int getAnio() {
        return Anio;
    }

    public void setEmpleado(Employee _employee) {
        this.Empleado = _employee;
    }

    public void setSalarios(List<Salary> _salaries) {
        this.Salarios = _salaries;
    }

    public void setAguinaldo(double _aguinaldo) {
        this.Aguinaldo = _aguinaldo;
    }

    public void setAnio(int _anio) {
        this.Anio = _anio;
    }
}
