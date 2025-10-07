<%-- 
    Document   : ventaForm
    Created on : 6/09/2025, 4:42:47 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Nueva Venta</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">
<div class="container py-4">
    <div class="card shadow-lg p-4 rounded-4" style="max-width: 600px; margin: auto;">
        <h3 class="mb-4 text-success">
            <i class="bi bi-cart-plus"></i> Registrar Venta
        </h3>

        <form action="VentaServlet" method="post">
            <input type="hidden" name="accion" value="insertar">

            <div class="mb-3">
                <label class="form-label">Código Producto</label>
                <input type="number" class="form-control" name="codigo_producto" required>
            </div>

            <div class="mb-3">
                <label class="form-label">ID Usuario</label>
                <input type="number" class="form-control" name="id_usuario" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Cantidad</label>
                <input type="number" class="form-control" name="cantidad" required min="1">
            </div>

            <div class="mb-3">
                <label class="form-label">Valor Total</label>
                <input type="number" step="0.01" class="form-control" name="valor_total" required>
            </div>

            <div class="d-flex gap-2">
                <button type="submit" class="btn btn-success">
                    <i class="bi bi-save"></i> Guardar
                </button>
                <a href="VentaServlet?accion=listar" class="btn btn-secondary">
                    <i class="bi bi-x-circle"></i> Cancelar
                </a>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
