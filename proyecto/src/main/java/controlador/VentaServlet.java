/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.VentaDAO;
import modelo.Venta;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Servlet que gestiona las operaciones relacionadas con las ventas.
 * Permite listar y registrar nuevas ventas.
 */
@WebServlet("/VentaServlet")
public class VentaServlet extends HttpServlet {

    // DAO que maneja la lógica de acceso a la base de datos
    private final VentaDAO ventaDAO = new VentaDAO();

    /**
     * Maneja peticiones GET (listar, mostrar formulario de nueva venta, etc.)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // soporte para caracteres especiales

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar"; // acción por defecto

        switch (accion) {
            case "listar":
                // Muestra todas las ventas en la tabla
                listarVentas(request, response);
                break;

            case "agregar":
                // Redirige al formulario de nueva venta
                request.getRequestDispatcher("ventaForm.jsp").forward(request, response);
                break;

            default:
                // Si no reconoce la acción, vuelve a listar
                listarVentas(request, response);
                break;
        }
    }

    /**
     * Maneja peticiones POST (insertar una nueva venta desde el formulario).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String accion = request.getParameter("accion");
        if ("insertar".equals(accion)) {
            insertarVenta(request, response);
        }
    }

    /**
     * Lista todas las ventas y las envía al JSP correspondiente.
     */
    private void listarVentas(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Venta> lista = ventaDAO.listar(); // obtiene todas las ventas
        request.setAttribute("ventas", lista); // pasa la lista al JSP
        request.getRequestDispatcher("ventas.jsp").forward(request, response);
    }

    /**
     * Inserta una nueva venta en la base de datos a partir de los datos del formulario.
     */
    private void insertarVenta(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try {
            // Recibe parámetros del formulario
            int codigoProducto = Integer.parseInt(request.getParameter("codigo_producto"));
            int idUsuario      = Integer.parseInt(request.getParameter("id_usuario"));
            int cantidad       = Integer.parseInt(request.getParameter("cantidad"));
            BigDecimal valorTotal  = new BigDecimal(request.getParameter("valor_total"));

            // Crea un objeto Venta con los datos
            Venta v = new Venta();
            v.setCodigoProducto(codigoProducto);
            v.setIdUsuario(idUsuario);
            v.setCantidad(cantidad);
            v.setValorTotal(valorTotal);

            // Inserta en BD
            boolean ok = ventaDAO.insertar(v);

            if (ok) {
                // Redirige al listado si todo salió bien
                response.sendRedirect("VentaServlet?accion=listar");
            } else {
                // Si falló, muestra error y vuelve al formulario
                request.setAttribute("error", "Error al insertar la venta.");
                request.getRequestDispatcher("ventaForm.jsp").forward(request, response);
            }

        } catch (Exception e) {
            // Maneja excepciones de parseo o SQL
            request.setAttribute("error", "Error al insertar venta: " + e.getMessage());
            request.getRequestDispatcher("ventaForm.jsp").forward(request, response);
        }
    }
}
