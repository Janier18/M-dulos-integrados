<%-- 
    Document   : registro
    Created on : 6/09/2025, 10:37:49 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro de Usuario</title>
    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">

    <div class="container d-flex align-items-center justify-content-center vh-100">
        <div class="card shadow-lg p-4 rounded-4" style="max-width: 400px; width: 100%;">
            
            <!-- Icono superior -->
            <div class="text-center mb-3">
                <i class="bi bi-person-circle display-1 text-primary"></i>
            </div>

            <h2 class="text-center text-primary mb-4">Registro de Usuario</h2>

            <form action="RegistroUsuario" method="post" accept-charset="UTF-8">
                <div class="mb-3">
                    <label class="form-label">Nombre</label>
                    <input type="text" class="form-control" name="nombre" placeholder="Ingresa tu nombre" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Apellidos</label>
                    <input type="text" class="form-control" name="apellidos" placeholder="Ingresa tus apellidos" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" class="form-control" name="email" placeholder="ejemplo@correo.com" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Contraseña</label>
                    <input type="password" class="form-control" name="contrasena" placeholder="********" required>
                </div>

                <button type="submit" class="btn btn-primary w-100">Registrar</button>
            </form>

            <!-- Enlace a login -->
            <div class="text-center mt-3">
                <small>¿Ya tienes cuenta? 
                    <a href="login.jsp" class="text-decoration-none">Inicia sesión</a>
                </small>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
