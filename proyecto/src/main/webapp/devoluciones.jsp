<%-- 
    Document   : devoluciones
    Created on : 16/09/2025, 7:40:27 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List, modelo.Devolucion" %>
<%
    List<Devolucion> devoluciones = (List<Devolucion>) request.getAttribute("devoluciones");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Gestión de Devoluciones</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f4f6f9;
        }
        .card {
            border-radius: 15px;
        }
        .card-header h4 {
            margin: 0;
        }
        .table th, .table td {
            vertical-align: middle;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="container mt-5">
        <div class="card shadow-lg">
            <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
                <h4>📦 Lista de Devoluciones</h4>
                <a href="DevolucionServlet?action=nuevo" class="btn btn-light btn-sm">➕ Nueva</a>
            </div>
            <div class="card-body">
                <table class="table table-striped table-hover">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Cantidad</th>
                            <th>Motivo</th>
                            <th>Fecha</th>
                            <th>Acciones</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            if (devoluciones != null && !devoluciones.isEmpty()) {
                                for (Devolucion d : devoluciones) {
                        %>
                        <tr>
                            <td><%= d.getIdDevolucion() %></td>
                            <td><%= d.getCantidadDevuelta() %></td>
                            <td><%= d.getMotivo() %></td>
                            <td><%= d.getFecha() %></td>
                            <td>
                                <a href="DevolucionServlet?action=eliminar&id=<%= d.getIdDevolucion() %>"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('¿Seguro que deseas eliminar la devolución #<%= d.getIdDevolucion() %>?');">
                                    🗑 Eliminar
                                </a>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="5" class="text-center text-muted">⚠ No hay devoluciones registradas</td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>
