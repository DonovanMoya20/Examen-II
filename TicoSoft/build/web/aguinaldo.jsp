<%-- 
    Document   : aguinaldo
    Created on : 28 abr 2026, 7:17:54 p. m.
    Author     : moyac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.pck.ticosoft.Employee"%>
<%@page import="model.pck.ticosoft.Salary"%>
<%@page import="model.pck.ticosoft.AguinaldoResult"%>
<%@page import="model.pck.ticosoft.User"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>TicoSoft RH - Aguinaldo</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body>

        <% User userSesion = (User) session.getAttribute("User"); %>

        <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
            <div class="container">
                <a class="navbar-brand fw-bold" href="AguinaldoServlet">
                    <span class="text-warning">TicoSoft</span> RH
                </a>
                <div class="ms-auto text-white small">
                    <%= userSesion.getName() %> <%= userSesion.getLastName() %>
                    &nbsp;|&nbsp;
                    <a href="LoginServlet" class="text-warning text-decoration-none">Salir</a>
                </div>
            </div>
        </nav>

        <div class="container mt-4">
            <h4 class="mb-4">Cálculo de Aguinaldo</h4>

            <%-- Mensaje de error si viene del servlet --%>
            <% String error = (String) request.getAttribute("error");
               if (error != null) { %>
                <div class="alert alert-danger"><%= error %></div>
            <% } %>

            <div class="card shadow-sm mb-4">
                <div class="card-header bg-dark text-white">Seleccionar Empleado</div>
                <div class="card-body">
                    <form method="POST" action="AguinaldoServlet">
                        <div class="row g-3 align-items-end">
                            <div class="col-md-6">
                                <label class="form-label">Empleado</label>
                                <select class="form-select" name="selEmpleado" required>
                                    <option value="">-- Seleccione --</option>
                                    <%
                                        List<Employee> empleadoList = (List<Employee>) request.getAttribute("empleadoList");
                                        if (empleadoList != null) {
                                            for (Employee emp : empleadoList) {
                                    %>
                                        <option value="<%= emp.getId() %>">
                                            <%= emp.getNombre() %> <%= emp.getApellido() %> — <%= emp.getCedula() %>
                                        </option>
                                    <%      }
                                        } %>
                                </select>
                            </div>
                            <div class="col-md-3">
                                <label class="form-label">Año</label>
                                <input type="number" class="form-control" name="txtAnio"
                                       placeholder="Ej: 2025" min="2000" max="2100" required>
                            </div>
                            <div class="col-md-3">
                                <button type="submit" class="btn btn-dark w-100">Calcular Aguinaldo</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>

            <%
                AguinaldoResult resultado = (AguinaldoResult) request.getAttribute("resultado");
                if (resultado != null) {
                    List<Salary> salarios = resultado.getSalarios();
                    Employee emp = resultado.getEmpleado();
            %>
            <div class="card shadow-sm">
                <div class="card-header bg-dark text-white">
                    Resultado — <%= emp.getNombre() %> <%= emp.getApellido() %>
                    &nbsp;<span class="badge bg-secondary"><%= emp.getCedula() %></span>
                </div>
                <div class="card-body">
                    <p class="text-muted mb-3">
                        Período: diciembre <%= resultado.getAnio() - 1 %> — noviembre <%= resultado.getAnio() %>
                    </p>

                    <% if (salarios == null || salarios.isEmpty()) { %>
                        <div class="alert alert-warning">
                            No se encontraron salarios registrados para este empleado en el período indicado.
                        </div>
                    <% } else { %>
                        <table class="table table-bordered table-hover table-sm">
                            <thead class="table-dark">
                                <tr>
                                    <th>Año</th>
                                    <th>Mes</th>
                                    <th class="text-end">Salario Bruto</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    String[] meses = {"", "Enero", "Febrero", "Marzo", "Abril", "Mayo",
                                                      "Junio", "Julio", "Agosto", "Setiembre",
                                                      "Octubre", "Noviembre", "Diciembre"};
                                    for (Salary sal : salarios) {
                                %>
                                <tr>
                                    <td><%= sal.getAnio() %></td>
                                    <td><%= meses[sal.getMes()] %></td>
                                    <td class="text-end">&#8353; <%= String.format("%,.2f", sal.getSalarioBruto()) %></td>
                                </tr>
                                <% } %>
                            </tbody>
                            <tfoot>
                                <tr class="table-warning fw-bold">
                                    <td colspan="2" class="text-end">Meses registrados:</td>
                                    <td class="text-end"><%= salarios.size() %></td>
                                </tr>
                                <tr class="table-success fw-bold fs-5">
                                    <td colspan="2" class="text-end">Aguinaldo estimado:</td>
                                    <td class="text-end">&#8353; <%= String.format("%,.2f", resultado.getAguinaldo()) %></td>
                                </tr>
                            </tfoot>
                        </table>
                        <p class="text-muted small mt-2">
                            * El aguinaldo se calcula como el promedio de los salarios brutos del período (máximo 12 meses).
                        </p>
                    <% } %>
                </div>
            </div>
            <% } %>
        </div>
    </body>
</html>
