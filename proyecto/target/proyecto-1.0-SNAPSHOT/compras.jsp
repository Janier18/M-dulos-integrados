<%-- 
    Document   : compras
    Created on : 8/09/2025, 9:06:56 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Compra" %>
<!DOCTYPE html>
<html>
<head>
    <title>Listado de Compras</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-dark text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0">📋 Listado de Compras</h4>
            <a href="CompraServlet?accion=agregar" class="btn btn-success">➕ Nueva Compra</a>
        </div>
        <div class="card-body">
            <table class="table table-striped table-hover align-middle text-center">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Código Producto</th>
                        <th>Cantidad</th>
                        <th>Precio</th>
                        <th>Total</th>
                        <th>Fecha</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    List<Compra> compras = (List<Compra>) request.getAttribute("compras");
                    if (compras != null && !compras.isEmpty()) {
                        for (Compra c : compras) {
                %>
                    <tr>
                        <td><%= c.getIdCompra() %></td>
                        <td><%= c.getCodigoProducto() %></td>
                        <td><%= c.getCantidad() %></td>
                        <td>$ <%= c.getPrecio() %></td>
                        <td class="fw-bold text-success">$ <%= c.getTotal() %></td>
                        <td><%= c.getFecha() %></td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="6" class="text-center text-muted">⚠ No hay compras registradas</td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
