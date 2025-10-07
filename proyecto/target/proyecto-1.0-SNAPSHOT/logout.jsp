<%-- 
    Document   : logout
    Created on : 6/09/2025, 11:03:41 a. m.
    Author     : suare
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Evitar que el navegador guarde en caché la sesión cerrada
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
    response.setHeader("Pragma", "no-cache"); // HTTP 1.0
    response.setDateHeader("Expires", 0); // Proxies

    // Cerrar la sesión
    if (session != null) {
        session.invalidate();
    }

    // Redirigir al login
    response.sendRedirect("login.jsp");
%>
