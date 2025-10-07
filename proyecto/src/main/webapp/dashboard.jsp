<%-- 
    Document   : dashboard
    Created on : 6/09/2025, 11:03:20 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Sistema de Ventas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: #f4f6f9;
            font-family: Arial, sans-serif;
        }
        .dashboard-container {
            margin-top: 60px;
        }
        .card {
            border-radius: 15px;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }
        .card:hover {
            transform: scale(1.05);
            box-shadow: 0px 8px 20px rgba(0,0,0,0.2);
        }
        .card-body {
            text-align: center;
        }
        .card-body h5 {
            margin-top: 10px;
            font-weight: bold;
        }
        .logout-btn {
            position: absolute;
            top: 20px;
            right: 30px;
        }
    </style>
</head>
<body>

<div class="container dashboard-container">
    <h1 class="text-center mb-5">📊 Dashboard - Sistema de Ventas - Doña Patricia</h1>

    <!-- Botón de cerrar sesión -->
    <div class="logout-btn">
        <a href="logout.jsp" class="btn btn-danger">🔒 Cerrar Sesión</a>
    </div>

    <div class="row g-4 justify-content-center">
        <!-- Usuarios -->
        <div class="col-md-3">
            <div class="card shadow">
                <div class="card-body">
                    <h5>👤 Usuarios</h5>
                    <a href="UsuarioServlet?accion=listar" class="btn btn-primary mt-2">Gestionar</a>
                </div>
            </div>
        </div>

        <!-- Productos -->
        <div class="col-md-3">
            <div class="card shadow">
                <div class="card-body">
                    <h5>📦 Productos</h5>
                    <a href="ProductoServlet?accion=listar" class="btn btn-primary mt-2">Gestionar</a>
                </div>
            </div>
        </div>

        <!-- Compras -->
        <div class="col-md-3">
            <div class="card shadow">
                <div class="card-body">
                    <h5>🛒 Compras</h5>
                    <a href="CompraServlet?accion=listar" class="btn btn-primary mt-2">Gestionar</a>
                </div>
            </div>
        </div>

        <!-- Ventas -->
        <div class="col-md-3">
            <div class="card shadow">
                <div class="card-body">
                    <h5>💰 Ventas</h5>
                    <a href="VentaServlet?accion=listar" class="btn btn-primary mt-2">Gestionar</a>
                </div>
            </div>
        </div>

        <!-- Devoluciones -->
        <div class="col-md-3">
            <div class="card shadow">
                <div class="card-body">
                    <h5>↩ Devoluciones</h5>
                    <a href="DevolucionServlet?accion=listar" class="btn btn-primary mt-2">Gestionar</a>
                </div>
            </div>
        </div>
    </div>
</div>

</body>
</html>
