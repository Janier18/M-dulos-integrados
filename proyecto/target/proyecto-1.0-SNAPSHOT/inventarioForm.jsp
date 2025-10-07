<%-- 
    Document   : inventarioForm
    Created on : 6/09/2025, 4:16:48 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Inventario" %>
<%
    Inventario inv = (Inventario) request.getAttribute("inventario");
    boolean edit = (inv != null);
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title><%= edit ? "Editar Inventario" : "Nuevo Inventario" %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg rounded-4">
        <div class="card-header bg-primary text-white d-flex justify-content-between align-items-center">
            <h4 class="mb-0">
                <i class="bi bi-box-seam"></i> <%= edit ? "Editar Inventario" : "Nuevo Inventario" %>
            </h4>
            <a href="InventarioServlet?accion=listar" class="btn btn-light btn-sm">
                <i class="bi bi-arrow-left-circle"></i> Volver
            </a>
        </div>
        <div class="card-body">
            <form action="InventarioServlet" method="post" class="needs-validation" novalidate>
                <% if (edit) { %>
                    <input type="hidden" name="id_inventario" value="<%= inv.getId_inventario() %>">
                <% } %>

                <div class="mb-3">
                    <label class="form-label fw-bold">Cantidad Producto</label>
                    <input type="number" class="form-control" name="cantidad_producto" required
                           value="<%= edit ? inv.getCantidad_producto() : "" %>">
                    <div class="invalid-feedback">Ingrese la cantidad del producto.</div>
                </div>

                <div class="mb-3">
                    <label class="form-label fw-bold">Atributo</label>
                    <input type="text" class="form-control" name="atributo"
                           value="<%= edit ? inv.getAtributo() : "" %>">
                </div>

                <button type="submit" class="btn btn-success">
                    <i class="bi bi-save"></i> Guardar
                </button>
                <a href="InventarioServlet?accion=listar" class="btn btn-secondary">
                    <i class="bi bi-x-circle"></i> Cancelar
                </a>
            </form>
        </div>
    </div>
</div>

<script>
    // Validación de Bootstrap
    (function () {
        'use strict'
        var forms = document.querySelectorAll('.needs-validation')
        Array.prototype.slice.call(forms).forEach(function (form) {
            form.addEventListener('submit', function (event) {
                if (!form.checkValidity()) {
                    event.preventDefault()
                    event.stopPropagation()
                }
                form.classList.add('was-validated')
            }, false)
        })
    })()
</script>

</body>
</html>
