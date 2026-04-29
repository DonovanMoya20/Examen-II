/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employees.pck.ticosoft;

import database.pck.ticosoft.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.pck.ticosoft.Employee;
import model.pck.ticosoft.Salary;
/**
 *
 * @author moyac
 */
public class EmpleadosDAO {
    
    public List<Employee> getAllEmpleados() {
        try {
            List<Employee> list = new ArrayList<>();
            Database db = new Database();
            Connection conn = db.getConnection();

            PreparedStatement pstat = conn.prepareStatement(
                "SELECT * FROM Empleados WHERE estado = 'ACTIVO' ORDER BY nombre;"
            );

            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id_empleado"));
                emp.setCedula(rs.getString("cedula"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApellido(rs.getString("apellido"));
                emp.setFechaIngreso(rs.getString("fecha_ingreso"));
                emp.setEstado(rs.getString("estado"));
                list.add(emp);
            }

            db.Close();
            return list;
        } catch (SQLException ex) {
            System.getLogger(EmpleadosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }

    public Employee getEmpleadoById(int idEmpleado) {
        try {
            Database db = new Database();
            Connection conn = db.getConnection();

            PreparedStatement pstat = conn.prepareStatement(
                "SELECT * FROM Empleados WHERE id_empleado = ?;"
            );
            pstat.setInt(1, idEmpleado);

            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id_empleado"));
                emp.setCedula(rs.getString("cedula"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApellido(rs.getString("apellido"));
                emp.setFechaIngreso(rs.getString("fecha_ingreso"));
                emp.setEstado(rs.getString("estado"));
                db.Close();
                return emp;
            }

            db.Close();
            return null;
        } catch (SQLException ex) {
            System.getLogger(EmpleadosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }

    public List<Salary> getSalariosAguinaldo(int idEmpleado, int anio) {
        try {
            List<Salary> list = new ArrayList<>();
            Database db = new Database();
            Connection conn = db.getConnection();

            PreparedStatement pstat = conn.prepareStatement(
                "SELECT * FROM Salarios " +
                "WHERE id_empleado = ? " +
                "AND ( " +
                "  (anio = ? AND mes = 12) " +
                "  OR " +
                "  (anio = ? AND mes BETWEEN 1 AND 11) " +
                ") " +
                "ORDER BY anio, mes;"
            );
            pstat.setInt(1, idEmpleado);
            pstat.setInt(2, anio - 1);  
            pstat.setInt(3, anio);       

            ResultSet rs = pstat.executeQuery();

            while (rs.next()) {
                Salary sal = new Salary();
                sal.setId(rs.getInt("id_salario"));
                sal.setIdEmpleado(rs.getInt("id_empleado"));
                sal.setAnio(rs.getInt("anio"));
                sal.setMes(rs.getInt("mes"));
                sal.setSalarioBruto(rs.getDouble("salario_bruto"));
                list.add(sal);
            }

            db.Close();
            return list;
        } catch (SQLException ex) {
            System.getLogger(EmpleadosDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return null;
        }
    }
}
