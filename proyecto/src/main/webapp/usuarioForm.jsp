<%-- 
    Document   : usuarioForm
    Created on : 6/09/2025, 11:36:16 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Usuario" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Formulario Usuario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">
<div class="container py-5">
    <%
        Usuario u = (Usuario) request.getAttribute("usuario");
        boolean edit = (u != null);
    %>

    <div class="card shadow-lg p-4 rounded-4" style="max-width: 720px; margin:auto;">
        <!-- Icono y título -->
        <div class="text-center mb-3">
            <i class="bi bi-person-badge display-4 text-primary"></i>
            <h3 class="mt-2"><%= (edit ? "Editar Usuario" : "Nuevo Usuario") %></h3>
        </div>

        <form action="UsuarioServlet" method="post" accept-charset="UTF-8">
            <input type="hidden" name="accion" value="<%= (edit ? "actualizar" : "agregar") %>">
            <% if (edit) { %>
                <input type="hidden" name="id_usuario" value="<%= u.getId_usuario() %>">
            <% } %>

            <div class="mb-3">
                <label class="form-label">Nombre</label>
                <input type="text" class="form-control" name="nombre" required 
                       value="<%= (edit ? u.getNombre() : "") %>">
            </div>

            <div class="mb-3">
                <label class="form-label">Apellidos</label>
                <input type="text" class="form-control" name="apellidos" required 
                       value="<%= (edit ? u.getApellidos() : "") %>">
            </div>

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" class="form-control" name="email" required 
                       value="<%= (edit ? u.getEmail() : "") %>">
            </div>

            <div class="mb-3">
                <label class="form-label">Contraseña</label>
                <input type="password" class="form-control" name="contrasena" required 
                       value="<%= (edit ? u.getContrasena() : "") %>">
            </div>

            <div class="d-flex gap-2 justify-content-end">
                <button type="submit" class="btn btn-primary">
                    <%= (edit ? "Actualizar" : "Guardar") %>
                </button>
                <a href="UsuarioServlet?accion=listar" class="btn btn-secondary">Cancelar</a>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
