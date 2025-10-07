/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.DevolucionDAO;       // DAO para manejar operaciones en la base de datos de devoluciones
import modelo.Devolucion;      // Modelo que representa una devolución

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

/**
 * Servlet que actúa como controlador para manejar las devoluciones.
 * Implementa el patrón MVC: recibe peticiones, llama al DAO y despacha a vistas (JSP).
 */
@WebServlet("/DevolucionServlet")  // URL de acceso al servlet
public class DevolucionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Objeto DAO para interactuar con la BD
    private DevolucionDAO devolucionDAO;

    /**
     * Inicializa el servlet y crea la instancia del DAO.
     */
    @Override
    public void init() {
        devolucionDAO = new DevolucionDAO();
    }

    /**
     * Maneja las peticiones GET (mostrar lista, formulario, insertar, eliminar).
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Se recibe la acción enviada en la URL (?action=xxx)
        String action = request.getParameter("action");
        if (action == null) action = "listar"; // Por defecto lista las devoluciones

        // Según la acción, se llama al método correspondiente
        switch (action) {
            case "nuevo": // Mostrar formulario para nueva devolución
                request.getRequestDispatcher("nuevaDevolucion.jsp").forward(request, response);
                break;
            case "insertar": // Insertar una nueva devolución
                insertarDevolucion(request, response);
                break;
            case "eliminar": // Eliminar devolución existente
                eliminarDevolucion(request, response);
                break;
            default: // Listar todas las devoluciones
                listarDevoluciones(request, response);
        }
    }

    /**
     * Maneja peticiones POST. 
     * Aquí se delega a doGet para centralizar el manejo de acciones.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * Lista todas las devoluciones desde la BD y las envía a la vista (devoluciones.jsp).
     */
    private void listarDevoluciones(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Devolucion> lista = devolucionDAO.listar();      // Consultar devoluciones en la BD
        request.setAttribute("devoluciones", lista);          // Guardar lista en request
        request.getRequestDispatcher("devoluciones.jsp").forward(request, response); // Ir a la vista
    }

    /**
     * Inserta una nueva devolución en la base de datos.
     */
    private void insertarDevolucion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Obtener parámetros del formulario
            int cantidad = Integer.parseInt(request.getParameter("cantidad_devuelta"));
            String motivo = request.getParameter("motivo");

            // Generar fecha actual del sistema
            Timestamp fecha = new Timestamp(System.currentTimeMillis());

            // Crear objeto devolución con los datos
            Devolucion d = new Devolucion();
            d.setCantidadDevuelta(cantidad);
            d.setMotivo(motivo);
            d.setFecha(fecha);

            // Insertar en la BD
            boolean ok = devolucionDAO.insertar(d);
            if (!ok) {
                // Si falla, mostrar error y volver al formulario
                request.setAttribute("error", "No se pudo insertar la devolución. Revisa logs.");
                request.getRequestDispatcher("nuevaDevolucion.jsp").forward(request, response);
                return;
            }

            // Si todo va bien, redirigir a la lista
            response.sendRedirect("DevolucionServlet?action=listar");

        } catch (NumberFormatException ex) {
            // Si la cantidad no es un número válido
            request.setAttribute("error", "Cantidad inválida.");
            request.getRequestDispatcher("nuevaDevolucion.jsp").forward(request, response);
        }
    }

    /**
     * Elimina una devolución existente de la BD según su ID.
     */
    private void eliminarDevolucion(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String idS = request.getParameter("id"); // ID recibido por la URL
        if (idS != null) {
            int id = Integer.parseInt(idS);
            devolucionDAO.eliminar(id); // Elimina la devolución en BD
        }
        response.sendRedirect("DevolucionServlet?action=listar"); // Volver al listado
    }
}
