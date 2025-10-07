<%-- 
    Document   : productoForm
    Created on : 6/09/2025, 12:13:39 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Producto" %>
<%
    Producto p = (Producto) request.getAttribute("producto");
    boolean edit = (p != null);
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= edit ? "Editar Producto" : "Nuevo Producto" %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">
<div class="container py-5">
    <div class="card shadow-lg rounded-4">
        <div class="card-header bg-primary text-white d-flex align-items-center">
            <i class="bi bi-box-seam me-2"></i>
            <h4 class="mb-0"><%= edit ? "Editar Producto" : "Nuevo Producto" %></h4>
        </div>
        <div class="card-body">
            <form action="ProductoServlet" method="post" onsubmit="return confirm('¿Deseas guardar los cambios del producto?');">

                <% if (edit) { %>
                    <!-- ID oculto solo si es edición -->
                    <input type="hidden" name="codigo_producto" value="<%= p.getCodigo_producto() %>">
                <% } %>

                <div class="mb-3">
                    <label class="form-label">Nombre</label>
                    <input type="text" class="form-control" name="nombre" placeholder="Ej: Gaseosa 1.5L" required
                           value="<%= (edit ? p.getNombre() : "") %>">
                </div>

                <div class="mb-3">
                    <label class="form-label">Categoría</label>
                    <input type="text" class="form-control" name="categoria" placeholder="Ej: Bebidas" required
                           value="<%= (edit ? p.getCategoria() : "") %>">
                </div>

                <div class="mb-3">
                    <label class="form-label">Precio</label>
                    <input type="number" class="form-control" name="precio" step="0.01" min="0" placeholder="Ej: 2500.00" required
                           value="<%= (edit ? p.getPrecio() : "") %>">
                </div>

                <div class="d-flex justify-content-between">
                    <a href="ProductoServlet?accion=listar" class="btn btn-secondary">
                        <i class="bi bi-x-circle"></i> Cancelar
                    </a>
                    <button type="submit" name="accion" value="<%= edit ? "actualizar" : "agregar" %>" 
                            class="btn btn-primary">
                        <i class="bi <%= edit ? "bi-pencil-square" : "bi-save" %>"></i>
                        <%= edit ? "Actualizar" : "Guardar" %>
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
