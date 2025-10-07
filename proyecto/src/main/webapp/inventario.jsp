<%-- 
    Document   : inventario
    Created on : 6/09/2025, 4:16:29 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Inventario" %>
<%
    List<Inventario> listaInventario = (List<Inventario>) request.getAttribute("listaInventario");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Inventario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0"><i class="bi bi-box-seam"></i> Gestión de Inventario</h4>
            <a href="InventarioServlet?accion=nuevo" class="btn btn-light btn-sm">
                <i class="bi bi-plus-circle"></i> Nuevo Inventario
            </a>
        </div>
        <div class="card-body">
            <table class="table table-hover table-bordered align-middle">
                <thead class="table-primary">
                    <tr>
                        <th>ID</th>
                        <th>Cantidad Producto</th>
                        <th>Atributo</th>
                        <th class="text-center">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    if (listaInventario != null && !listaInventario.isEmpty()) {
                        for (Inventario inv : listaInventario) {
                %>
                    <tr>
                        <td><%= inv.getId_inventario() %></td>
                        <td><%= inv.getCantidad_producto() %></td>
                        <td><%= inv.getAtributo() %></td>
                        <td class="text-center">
                            <a href="InventarioServlet?accion=editar&id=<%= inv.getId_inventario() %>" class="btn btn-warning btn-sm">
                                <i class="bi bi-pencil-square"></i> Editar
                            </a>
                            <a href="InventarioServlet?accion=eliminar&id=<%= inv.getId_inventario() %>" 
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('¿Eliminar este inventario?');">
                                <i class="bi bi-trash"></i> Eliminar
                            </a>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="4" class="text-center text-muted">No hay registros</td>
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
