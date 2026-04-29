/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package employees.pck.ticosoft;


import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.pck.ticosoft.Employee;
import model.pck.ticosoft.AguinaldoResult;
import model.pck.ticosoft.Salary;

public class AguinaldoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("User") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        EmpleadosDAO dao = new EmpleadosDAO();
        request.setAttribute("empleadoList", dao.getAllEmpleados());
        request.getRequestDispatcher("aguinaldo.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("User") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String idParam  = request.getParameter("selEmpleado");
        String anioParam = request.getParameter("txtAnio");

        if (idParam == null || idParam.equals("") || anioParam == null || anioParam.equals("")) {
            request.setAttribute("error", "Debe seleccionar un empleado e ingresar el año.");
            EmpleadosDAO dao = new EmpleadosDAO();
            request.setAttribute("empleadoList", dao.getAllEmpleados());
            request.getRequestDispatcher("aguinaldo.jsp").forward(request, response);
            return;
        }

        int idEmpleado = Integer.parseInt(idParam);
        int anio       = Integer.parseInt(anioParam);

        EmpleadosDAO dao = new EmpleadosDAO();

        Employee employee = dao.getEmpleadoById(idEmpleado);

        List<Salary> salaries = dao.getSalariosAguinaldo(idEmpleado, anio);

        AguinaldoCalculator calculator = new AguinaldoCalculator();
        double aguinaldo = calculator.calcular(salaries);

        AguinaldoResult result = new AguinaldoResult();
        result.setEmpleado(employee);
        result.setSalarios(salaries);
        result.setAguinaldo(aguinaldo);
        result.setAnio(anio);

        request.setAttribute("resultado",    result);
        request.setAttribute("empleadoList", dao.getAllEmpleados());
        request.getRequestDispatcher("aguinaldo.jsp").forward(request, response);
    }
}
