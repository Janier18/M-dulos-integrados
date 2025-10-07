/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.CompraDAO;       // Acceso a datos para manejar compras en la BD
import modelo.Compra;      // Modelo que representa una compra

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Servlet encargado de manejar las peticiones relacionadas con "Compra".
 * Actúa como controlador en el patrón MVC.
 */
@WebServlet("/CompraServlet")   // URL para acceder al servlet
public class CompraServlet extends HttpServlet {

    // Objeto DAO para interactuar con la base de datos de compras
    private final CompraDAO compraDAO = new CompraDAO();

    /**
     * Maneja las peticiones GET (consultar, mostrar formularios, etc.)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // Asegura que acepte caracteres especiales (tildes, ñ, etc.)

        // Se recibe la acción desde la URL (?accion=xxx)
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar"; // Si no se envía acción, por defecto se listan las compras

        // Dependiendo de la acción, se ejecuta el flujo
        switch (accion) {
            case "agregar": // Muestra el formulario de agregar nueva compra
                request.getRequestDispatcher("compraForm.jsp").forward(request, response);
                break;
            case "listar": // Lista todas las compras registradas
            default:
                listarCompras(request, response);
                break;
        }
    }

    /**
     * Maneja las peticiones POST (generalmente insertar o actualizar registros).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // Soporta caracteres especiales

        // Se recibe la acción desde el formulario
        String accion = request.getParameter("accion");
        if ("insertar".equals(accion)) { // Si la acción es insertar, se guarda la compra
            insertarCompra(request, response);
        } else { // En cualquier otro caso, vuelve a listar
            response.sendRedirect("CompraServlet?accion=listar");
        }
    }

    /**
     * Método auxiliar para listar las compras desde el DAO y enviarlas a la vista.
     */
    private void listarCompras(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Compra> compras = compraDAO.listar(); // Se consultan todas las compras
        request.setAttribute("compras", compras);  // Se guardan en el request para pasarlas a la vista
        request.getRequestDispatcher("compras.jsp").forward(request, response); // Se redirige a la vista
    }

    /**
     * Método para insertar una nueva compra en la BD.
     */
    private void insertarCompra(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Se capturan los parámetros del formulario
            int codigoProducto = Integer.parseInt(request.getParameter("codigo_producto"));
            int cantidad       = Integer.parseInt(request.getParameter("cantidad"));
            BigDecimal precio  = new BigDecimal(request.getParameter("precio"));
            BigDecimal total   = new BigDecimal(request.getParameter("total"));

            // Opción: calcular el total en el servidor para más seguridad
            // BigDecimal total = precio.multiply(BigDecimal.valueOf(cantidad));

            // Se crea el objeto compra con los datos recibidos
            Compra c = new Compra();
            c.setCodigoProducto(codigoProducto);
            c.setCantidad(cantidad);
            c.setPrecio(precio);
            c.setTotal(total);

            // Se guarda en la base de datos
            compraDAO.insertar(c);

            // Se redirige nuevamente al listado
            response.sendRedirect("CompraServlet?accion=listar");
        } catch (Exception e) {
            // Si ocurre error, se envía el mensaje a la vista del formulario
            request.setAttribute("error", "No se pudo guardar la compra: " + e.getMessage());
            request.getRequestDispatcher("compraForm.jsp").forward(request, response);
        }
    }
}
