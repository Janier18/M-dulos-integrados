<%-- 
    Document   : error
    Created on : 6/09/2025, 10:38:35 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String error = (String) request.getAttribute("error");
    if (error == null) error = "Ocurrió un error inesperado.";
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Error - Sistema de Ventas</title>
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
    <div class="card shadow-lg border-danger">
        <div class="card-header bg-danger text-white">
            <h4 class="mb-0">❌ Error</h4>
        </div>
        <div class="card-body">
            <p class="text-danger fw-bold"><%= error %></p>
            <a href="registro.jsp" class="btn btn-primary">⬅ Volver al formulario</a>
        </div>
    </div>
</div>
</body>
</html>
