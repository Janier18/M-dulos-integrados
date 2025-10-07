<%-- 
    Document   : nuevaDevolucion
    Created on : 16/09/2025, 7:41:41 p. m.
    Author     : suare
--%>

<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nueva Devolución</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="card shadow-lg rounded-4">
            <div class="card-header bg-success text-white d-flex align-items-center">
                <i class="bi bi-arrow-counterclockwise me-2"></i>
                <h4 class="mb-0">Registrar Devolución</h4>
            </div>
            <div class="card-body">
                <% if (request.getAttribute("error") != null) { %>
                    <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
                <% } %>

                <form action="DevolucionServlet" method="post" onsubmit="return confirm('¿Deseas guardar esta devolución?');">
                    <input type="hidden" name="action" value="insertar">

                    <div class="mb-3">
                        <label class="form-label">Cantidad Devuelta</label>
                        <input type="number" name="cantidad_devuelta" class="form-control" 
                               placeholder="Ej: 5" required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Motivo</label>
                        <textarea name="motivo" rows="4" class="form-control" 
                                  placeholder="Describe el motivo de la devolución..." required></textarea>
                    </div>

                    <div class="d-flex justify-content-between">
                        <a href="DevolucionServlet?action=listar" class="btn btn-secondary">
                            <i class="bi bi-x-circle"></i> Cancelar
                        </a>
                        <button type="submit" class="btn btn-success">
                            <i class="bi bi-save"></i> Guardar
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
