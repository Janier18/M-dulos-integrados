<%-- 
    Document   : usuarios
    Created on : 6/09/2025, 11:35:51 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, modelo.Usuario" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Lista de Usuarios</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">
<div class="container py-4">
    <!-- Encabezado -->
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="text-primary">
            <i class="bi bi-people-fill"></i> Usuarios
        </h2>
        <a href="UsuarioServlet?accion=nuevo" class="btn btn-success">
            <i class="bi bi-person-plus"></i> Nuevo usuario
        </a>
    </div>

    <%
        List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
    %>

    <!-- Tabla en card -->
    <div class="card shadow-lg rounded-4">
        <div class="card-body p-0">
            <table class="table table-hover mb-0">
                <thead class="table-primary">
                    <tr>
                        <th>ID</th>
                        <th>Nombre</th>
                        <th>Apellidos</th>
                        <th>Email</th>
                        <th style="width:180px">Acciones</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    if (usuarios != null && !usuarios.isEmpty()) {
                        for (Usuario u : usuarios) {
                %>
                    <tr>
                        <td><%= u.getId_usuario() %></td>
                        <td><%= u.getNombre() %></td>
                        <td><%= u.getApellidos() %></td>
                        <td><%= u.getEmail() %></td>
                        <td>
                            <a href="UsuarioServlet?accion=editar&id=<%=u.getId_usuario()%>" 
                               class="btn btn-sm btn-primary">
                                <i class="bi bi-pencil-square"></i> Editar
                            </a>
                            <a href="UsuarioServlet?accion=eliminar&id=<%=u.getId_usuario()%>" 
                               class="btn btn-sm btn-danger"
                               onclick="return confirm('¿Eliminar este usuario?');">
                                <i class="bi bi-trash"></i> Eliminar
                            </a>
                        </td>
                    </tr>
                <%
                        }
                    } else {
                %>
                    <tr>
                        <td colspan="5" class="text-center p-3">No hay usuarios registrados.</td>
                    </tr>
                <%
                    }
                %>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Volver -->
    <a href="dashboard.jsp" class="btn btn-secondary mt-3">
        <i class="bi bi-arrow-left-circle"></i> Volver al dashboard
    </a>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
