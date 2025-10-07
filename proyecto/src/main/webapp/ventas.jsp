<%-- 
    Document   : ventas
    Created on : 6/09/2025, 4:42:27 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, modelo.Venta" %>
<%
    List<Venta> ventas = (List<Venta>) request.getAttribute("ventas");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Ventas</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg rounded-4">
        <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0"><i class="bi bi-receipt-cutoff"></i> Listado de Ventas</h4>
            <a href="VentaServlet?accion=agregar" class="btn btn-light btn-sm">
                <i class="bi bi-cart-plus"></i> Nueva Venta
            </a>
        </div>
        <div class="card-body">
            <table class="table table-bordered table-hover table-striped">
                <thead class="table-dark">
                    <tr>
                        <th>ID Venta</th>
                        <th>Código Producto</th>
                        <th>Nombre Producto</th>
                        <th>ID Usuario</th>
                        <th>Cantidad</th>
                        <th>Valor Total</th>
                        <th>Fecha</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    if (ventas != null && !ventas.isEmpty()) {
                        for (Venta v : ventas) {
                %>
                    <tr>
                        <td><%= v.getIdVenta() %></td>
                        <td><%= v.getCodigoProducto() %></td>
                        <td><%= v.getNombreProducto() %></td>
                        <td><%= v.getIdUsuario() %></td>
                        <td><%= v.getCantidad() %></td>
                        <td>$ <%= v.getValorTotal() %></td>
                        <td><%= v.getFecha() %></td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="7" class="text-center text-muted">
                            ⚠️ No hay ventas registradas.
                        </td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
