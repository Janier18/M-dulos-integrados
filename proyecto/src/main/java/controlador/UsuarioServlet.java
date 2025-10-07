/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Usuario;
import modelo.UsuarioDAO;

import java.io.IOException;
import java.util.List;

/**
 * Servlet que maneja las operaciones CRUD de usuarios.
 * Permite listar, crear, editar y eliminar registros de la tabla "usuarios".
 */
@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    // Instancia del DAO que gestiona la conexión y consultas a la base de datos
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    /**
     * Maneja peticiones GET (mostrar formularios, listar o eliminar usuarios).
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8"); // asegura soporte para tildes/ñ
        String accion = request.getParameter("accion");

        // Si no se envía acción, por defecto mostramos lista
        if (accion == null) accion = "listar";

        switch (accion) {
            case "listar":
                // Obtiene todos los usuarios desde la BD
                List<Usuario> lista = usuarioDAO.listar();
                // Envía la lista como atributo al JSP
                request.setAttribute("usuarios", lista);
                // Redirige a la vista que muestra los usuarios
                request.getRequestDispatcher("usuarios.jsp").forward(request, response);
                break;

            case "nuevo":
                // Redirige a un formulario vacío para crear nuevo usuario
                request.getRequestDispatcher("usuarioForm.jsp").forward(request, response);
                break;

            case "editar":
                try {
                    // Obtiene ID del usuario a editar
                    int id = Integer.parseInt(request.getParameter("id"));
                    Usuario u = usuarioDAO.obtenerPorId(id);

                    if (u != null) {
                        // Envía el usuario como atributo al formulario para editar
                        request.setAttribute("usuario", u);
                        request.getRequestDispatcher("usuarioForm.jsp").forward(request, response);
                    } else {
                        // Si no existe, vuelve a la lista
                        response.sendRedirect("UsuarioServlet?accion=listar");
                    }
                } catch (NumberFormatException e) {
                    // Si el ID no es válido, regresa al listado
                    response.sendRedirect("UsuarioServlet?accion=listar");
                }
                break;

            case "eliminar":
                try {
                    int idDel = Integer.parseInt(request.getParameter("id"));
                    usuarioDAO.eliminar(idDel); // elimina el usuario en BD
                } catch (NumberFormatException e) {
                    // Si el ID no es válido, lo ignora
                }
                // Siempre vuelve al listado tras eliminar
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;

            default:
                // Cualquier acción inválida redirige al listado
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;
        }
    }

    /**
     * Maneja peticiones POST (crear o actualizar usuarios desde formularios).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String accion = request.getParameter("accion");

        if ("agregar".equals(accion)) {
            // Crear nuevo usuario
            Usuario u = new Usuario();
            u.setNombre(request.getParameter("nombre"));
            u.setApellidos(request.getParameter("apellidos"));
            u.setEmail(request.getParameter("email"));
            u.setContrasena(request.getParameter("contrasena"));

            // Guarda en BD
            usuarioDAO.registrar(u);

            // Vuelve al listado
            response.sendRedirect("UsuarioServlet?accion=listar");
            return;
        }

        if ("actualizar".equals(accion)) {
            try {
                // Editar usuario existente
                Usuario u = new Usuario();
                u.setId_usuario(Integer.parseInt(request.getParameter("id_usuario")));
                u.setNombre(request.getParameter("nombre"));
                u.setApellidos(request.getParameter("apellidos"));
                u.setEmail(request.getParameter("email"));
                u.setContrasena(request.getParameter("contrasena"));

                // Actualiza en BD
                usuarioDAO.editar(u);
            } catch (NumberFormatException e) {
                // Si el ID no es válido, no hace nada
            }

            // Vuelve al listado
            response.sendRedirect("UsuarioServlet?accion=listar");
        }
    }
}
