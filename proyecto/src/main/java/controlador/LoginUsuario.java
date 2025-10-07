/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.Usuario;      // Clase que representa al usuario (modelo)
import modelo.UsuarioDAO;   // DAO para acceder a la base de datos de usuarios

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet encargado del inicio de sesión de los usuarios.
 * Valida credenciales y redirige según el rol del usuario.
 */
@WebServlet("/LoginUsuario")   // URL para acceder al servlet de login
public class LoginUsuario extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Objeto DAO para validar credenciales contra la BD
    private UsuarioDAO usuarioDAO;

    /**
     * Inicializa el servlet y crea la instancia del DAO.
     */
    @Override
    public void init() {
        usuarioDAO = new UsuarioDAO();
    }

    /**
     * Maneja las peticiones POST (cuando se envía el formulario de login).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Captura de parámetros enviados desde el formulario de login
        String email = request.getParameter("email");          // Correo ingresado
        String contrasena = request.getParameter("contrasena"); // Contraseña ingresada

        // Llamada al DAO para validar usuario y contraseña
        Usuario usuario = usuarioDAO.login(email, contrasena);

        // Si el login es exitoso
        if (usuario != null) {
            // Crear o recuperar la sesión del usuario
            HttpSession session = request.getSession();
            session.setAttribute("usuario", usuario); // Guarda el objeto Usuario completo en sesión

            // Verificación de rol (por defecto, "EMPLEADO" si está vacío o null)
            String rol = usuario.getRol() != null ? usuario.getRol().toUpperCase() : "EMPLEADO";

            // Redirección según el rol del usuario
            if ("ADMIN".equals(rol)) {
                response.sendRedirect("dashboard.jsp");  // Vista de administración
            } else {
                response.sendRedirect("index.html");     // Vista para empleados/usuarios normales
            }
        } else {
            // Si las credenciales son incorrectas, se vuelve al login con un mensaje de error
            request.setAttribute("error", "Correo o contraseña incorrectos");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
