/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employees.pck.ticosoft;

import java.util.List;
import model.pck.ticosoft.Salary;
/**
 *
 * @author moyac
 */
public class AguinaldoCalculator {
    public double calcular(List<Salary> salaries) {
        if (salaries == null || salaries.isEmpty()) {
            return 0;
        }

        double total = 0;
        for (Salary s : salaries) {
            total += s.getSalarioBruto();
        }

        return Math.round((total / salaries.size()) * 100.0) / 100.0;
    }
}

