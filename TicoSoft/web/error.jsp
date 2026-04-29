<%-- 
    Document   : error
    Created on : 28 abr 2026, 7:17:46 p. m.
    Author     : moyac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>TicoSoft RH - Error</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <nav class="navbar navbar-dark bg-dark">
            <div class="container">
                <a class="navbar-brand fw-bold" href="#">
                    <span class="text-warning">TicoSoft</span> RH
                </a>
            </div>
        </nav>
        <div class="d-flex justify-content-center align-items-center" style="min-height: 80vh;">
            <div class="text-center">
                <h2 class="text-danger">Acceso denegado</h2>
                <p class="text-muted">Correo o contraseña incorrectos.</p>
                <a href="login.jsp" class="btn btn-dark">Volver al login</a>
            </div>
        </div>
    </body>
</html>
