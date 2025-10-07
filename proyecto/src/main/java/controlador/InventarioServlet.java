/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.InventarioDAO;       // DAO que gestiona operaciones con la tabla inventario en la BD
import modelo.Inventario;      // Modelo que representa un registro de inventario

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet controlador del inventario.
 * Maneja las operaciones CRUD: listar, agregar, editar y eliminar.
 */
@WebServlet("/InventarioServlet")   // URL para acceder al servlet
public class InventarioServlet extends HttpServlet {

    // Instancia del DAO para acceder a la base de datos
    private InventarioDAO dao = new InventarioDAO();

    /**
     * Maneja las peticiones GET (mostrar lista, formulario, eliminar, editar).
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Se obtiene la acción desde la URL (?accion=xxx)
        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar"; // Por defecto se listan los registros de inventario
        }

        // Flujo según la acción solicitada
        switch (accion) {
            case "nuevo": // Mostrar formulario para nuevo inventario
                request.getRequestDispatcher("inventarioForm.jsp").forward(request, response);
                break;

            case "editar": // Cargar datos de un inventario existente para editarlos
                int idEdit = Integer.parseInt(request.getParameter("id"));
                Inventario invEdit = dao.obtenerPorId(idEdit); // Buscar registro en BD
                request.setAttribute("inventario", invEdit);   // Pasar a la vista
                request.getRequestDispatcher("inventarioForm.jsp").forward(request, response);
                break;

            case "eliminar": // Eliminar inventario por ID
                int idDel = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idDel); // Ejecutar eliminación en BD
                response.sendRedirect("InventarioServlet?accion=listar"); // Volver al listado
                break;

            default: // "listar": Mostrar todos los registros del inventario
                List<Inventario> lista = dao.listar();  // Consultar BD
                request.setAttribute("listaInventario", lista); // Guardar en el request
                request.getRequestDispatcher("inventario.jsp").forward(request, response); // Ir a vista
                break;
        }
    }

    /**
     * Maneja las peticiones POST (insertar o actualizar inventario).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener valores desde el formulario
        // Si id viene vacío o null => es un nuevo registro
        int id = request.getParameter("id_inventario") != null && !request.getParameter("id_inventario").isEmpty()
                ? Integer.parseInt(request.getParameter("id_inventario")) : 0;

        int cantidad = Integer.parseInt(request.getParameter("cantidad_producto")); // cantidad de productos
        String atributo = request.getParameter("atributo"); // atributo adicional (ej: descripción)

        // Crear objeto Inventario con los datos
        Inventario inv = new Inventario();
        inv.setId_inventario(id);
        inv.setCantidad_producto(cantidad);
        inv.setAtributo(atributo);

        // Decidir si es inserción o edición
        if (id == 0) {
            dao.agregar(inv); // Nuevo inventario
        } else {
            dao.editar(inv); // Actualizar existente
        }

        // Redirigir al listado de inventario
        response.sendRedirect("InventarioServlet?accion=listar");
    }
}
