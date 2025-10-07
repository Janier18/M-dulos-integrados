/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Usuario;      // Clase modelo que representa al usuario
import modelo.UsuarioDAO;   // DAO para operaciones en la base de datos de usuarios

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet encargado del registro de nuevos usuarios.
 * Recibe datos desde el formulario de registro y los guarda en la BD.
 */
@WebServlet("/RegistroUsuario")   // URL de acceso al servlet
public class RegistroUsuarioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // DAO para gestionar usuarios en la base de datos
    private UsuarioDAO usuarioDAO;

    /**
     * Inicializa el servlet creando la instancia de UsuarioDAO.
     */
    @Override
    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    /**
     * Maneja las peticiones POST (cuando el usuario envía el formulario de registro).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Se obtienen los datos enviados desde el formulario
        String nombre = request.getParameter("nombre");
        String apellidos = request.getParameter("apellidos");
        String email = request.getParameter("email");
        String contrasena = request.getParameter("contrasena");

        // Verificar si se envió el rol desde el formulario
        // Si no viene, se asigna el rol "EMPLEADO" por defecto
        String rol = request.getParameter("rol");
        if (rol == null || rol.isEmpty()) {
            rol = "EMPLEADO"; // Valor predeterminado
        }

        // Crear objeto Usuario y asignar valores
        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setApellidos(apellidos);
        u.setEmail(email);
        u.setContrasena(contrasena);
        u.setRol(rol);

        // Registrar el usuario en la BD
        boolean ok = usuarioDAO.registrar(u);

        // Si el registro fue exitoso
        if (ok) {
            // Redirige al login con un parámetro indicando éxito
            response.sendRedirect("login.jsp?registro=ok");
        } else {
            // Si falla, devuelve al formulario de registro con un mensaje de error
            request.setAttribute("error", "No se pudo registrar (email posiblemente ya exista).");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
        }
    }
}

