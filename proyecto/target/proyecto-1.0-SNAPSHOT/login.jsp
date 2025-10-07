<%-- 
    Document   : login
    Created on : 6/09/2025, 10:58:48 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Iniciar Sesión</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
    <style>
        body {
            background: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .login-card {
            width: 100%;
            max-width: 380px;
            border-radius: 12px;
        }
    </style>
</head>
<body>

<div class="card shadow-lg p-4 login-card">
    <div class="text-center mb-4">
        <i class="bi bi-shop display-3 text-primary"></i>
        <h3 class="fw-bold mt-2">Sistema de Ventas - Doña Patricia</h3>
        <p class="text-muted">Inicia sesión para continuar</p>
    </div>

    <form action="LoginUsuario" method="post" class="needs-validation" novalidate>
        <div class="mb-3">
            <label class="form-label fw-bold">Correo electrónico</label>
            <div class="input-group">
                <span class="input-group-text"><i class="bi bi-envelope"></i></span>
                <input type="email" name="email" class="form-control" placeholder="usuario@correo.com" required>
                <div class="invalid-feedback">Ingrese un correo válido.</div>
            </div>
        </div>

        <div class="mb-3">
            <label class="form-label fw-bold">Contraseña</label>
            <div class="input-group">
                <span class="input-group-text"><i class="bi bi-lock"></i></span>
                <input type="password" name="contrasena" class="form-control" placeholder="********" required>
                <div class="invalid-feedback">Ingrese su contraseña.</div>
            </div>
        </div>

        <button type="submit" class="btn btn-primary w-100">
            <i class="bi bi-box-arrow-in-right"></i> Ingresar
        </button>
    </form>

    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <div class="alert alert-danger mt-3 text-center" role="alert">
            <i class="bi bi-exclamation-triangle"></i> <%= error %>
        </div>
    <% } %>

    <!-- 🔹 Opción de registro -->
    <div class="text-center mt-3">
        <p class="mb-0">¿No tienes cuenta? 
            <a href="registro.jsp" class="fw-bold text-decoration-none">Regístrate aquí</a>
        </p>
    </div>
</div>

<script>
    // Validación Bootstrap
    (() => {
        'use strict'
        const forms = document.querySelectorAll('.needs-validation')
        Array.from(forms).forEach(form => {
            form.addEventListener('submit', event => {
                if (!form.checkValidity()) {
                    event.preventDefault()
                    event.stopPropagation()
                }
                form.classList.add('was-validated')
            }, false)
        })
    })()
</script>

</body>
</html>
