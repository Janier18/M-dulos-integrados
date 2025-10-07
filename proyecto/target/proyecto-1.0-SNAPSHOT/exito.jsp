<%-- 
    Document   : exito
    Created on : 6/09/2025, 10:38:25 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro Exitoso</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f4f6f9;
        }
        .card {
            border-radius: 15px;
        }
    </style>
</head>
<body>
<div class="container mt-5">
    <div class="card shadow-lg border-success">
        <div class="card-header bg-success text-white">
            <h4 class="mb-0">✅ Registro exitoso</h4>
        </div>
        <div class="card-body text-center">
            <p class="text-success fw-bold">Usuario registrado correctamente.</p>
            <a href="registro.jsp" class="btn btn-primary">➕ Registrar otro usuario</a>
            <a href="login.jsp" class="btn btn-secondary">🔑 Ir al login</a>
        </div>
    </div>
</div>
</body>
</html>
