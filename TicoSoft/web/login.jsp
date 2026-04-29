<%-- 
    Document   : login
    Created on : 28 abr 2026, 7:17:32 p. m.
    Author     : moyac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>TicoSoft RH - Login</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js"></script>
    </head>
    <body>
        <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
            <div class="container">
                <a class="navbar-brand fw-bold" href="#">
                    <span class="text-warning">TicoSoft</span> RH
                </a>
            </div>
        </nav>

        <div class="d-flex justify-content-center align-items-center" style="min-height: 80vh;">
            <div class="card shadow" style="width: 22rem;">
                <div class="card-header bg-dark text-white">
                    <strong>Iniciar Sesión</strong>
                </div>
                <div class="card-body">
                    <form method="POST" action="LoginServlet">
                        <div class="form-floating mb-3">
                            <input type="email" class="form-control" id="floatingEmail"
                                   name="txtEmail" placeholder="correo@empresa.com">
                            <label for="floatingEmail">Correo electrónico</label>
                        </div>
                        <div class="form-floating mb-3">
                            <input type="password" class="form-control" id="floatingPwd"
                                   name="txtPwd" placeholder="Contraseña">
                            <label for="floatingPwd">Contraseña</label>
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-dark">Ingresar</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </body>
</html>
