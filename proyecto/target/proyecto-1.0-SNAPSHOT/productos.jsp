<%-- 
    Document   : productos
    Created on : 6/09/2025, 12:13:17 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Producto" %>

<%
    List<Producto> lista = (List<Producto>) request.getAttribute("listaProductos");
%>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Productos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">

<div class="container py-5">
    <div class="card shadow-lg rounded-4">
        <div class="card-header bg-primary text-white d-flex align-items-center justify-content-between">
            <h4 class="mb-0">
                <i class="bi bi-box-seam me-2"></i> Gestión de Productos
            </h4>
            <a href="ProductoServlet?accion=nuevo" class="btn btn-light btn-sm">
                <i class="bi bi-plus-circle"></i> Nuevo Producto
            </a>
        </div>
        <div class="card-body">
            <table class="table table-hover align-middle">
                <thead class="table-dark">
                    <tr>
                        <th>Código</th>
                        <th>Nombre</th>
                        <th>Categoría</th>
                        <th>Precio</th>
                        <th class="text-center">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    if (lista != null && !lista.isEmpty()) {
                        for (Producto p : lista) {
                %>
                    <tr>
                        <td><%= p.getCodigo_producto() %></td>
                        <td><%= p.getNombre() %></td>
                        <td><%= p.getCategoria() %></td>
                        <td>$ <%= p.getPrecio() %></td>
                        <td class="text-center">
                            <a href="ProductoServlet?accion=editar&id=<%= p.getCodigo_producto() %>" 
                               class="btn btn-warning btn-sm me-1">
                                <i class="bi bi-pencil-square"></i> Editar
                            </a>
                            <a href="ProductoServlet?accion=eliminar&id=<%= p.getCodigo_producto() %>" 
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('¿Seguro que deseas eliminar este producto?');">
                                <i class="bi bi-trash"></i> Eliminar
                            </a>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="5" class="text-center text-muted">
                            <i class="bi bi-info-circle"></i> No hay productos registrados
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

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
