/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ProductoDAO;      // DAO que maneja las operaciones en la tabla productos de la BD
import modelo.Producto;      // Modelo que representa un producto

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

/**
 * Servlet controlador para la entidad Producto.
 * Maneja las operaciones CRUD: listar, agregar, editar y eliminar productos.
 */
@WebServlet("/ProductoServlet")   // URL de acceso al servlet
public class ProductoServlet extends HttpServlet {

    // Instancia del DAO para interactuar con la base de datos
    private ProductoDAO dao = new ProductoDAO();

    /**
     * Maneja las peticiones GET (mostrar formulario, listar, editar, eliminar).
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Se recibe la acción desde la URL (?accion=xxx)
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar"; // Acción por defecto

        // Flujo de acciones
        switch (accion) {
            case "nuevo": // Mostrar formulario para un nuevo producto
                request.getRequestDispatcher("productoForm.jsp").forward(request, response);
                break;

            case "editar": // Cargar datos de un producto existente para editarlos
                int idEditar = Integer.parseInt(request.getParameter("id"));
                Producto productoEditar = dao.obtenerPorId(idEditar); // Consultar producto en BD
                request.setAttribute("producto", productoEditar);    // Pasar el objeto a la vista
                request.setAttribute("edit", true);                  // Flag para diferenciar edición
                request.getRequestDispatcher("productoForm.jsp").forward(request, response);
                break;

            case "eliminar": // Eliminar un producto por su ID
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar); // Borrar en BD
                response.sendRedirect("ProductoServlet?accion=listar"); // Volver al listado
                break;

            case "listar": // Listar todos los productos
            default:
                List<Producto> lista = dao.listar(); // Obtener lista de productos
                request.setAttribute("listaProductos", lista); // Guardar en request
                request.getRequestDispatcher("productos.jsp").forward(request, response); // Ir a vista
                break;
        }
    }

    /**
     * Maneja las peticiones POST (insertar o actualizar productos).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Capturar valores del formulario
        String id = request.getParameter("codigo_producto");  // Puede ser vacío si es un nuevo producto
        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        double precio = Double.parseDouble(request.getParameter("precio"));

        // Crear objeto producto con los datos recibidos
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setCategoria(categoria);
        p.setPrecio(precio);

        // Verificar si es nuevo o edición
        if (id == null || id.isEmpty()) {
            // Nuevo producto → INSERT
            dao.agregar(p);
        } else {
            // Producto existente → UPDATE
            p.setCodigo_producto(Integer.parseInt(id));
            dao.editar(p);
        }

        // Redirigir al listado de productos
        response.sendRedirect("ProductoServlet?accion=listar");
    }
}
