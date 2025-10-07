/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Usuario
 * Encargado de manejar las operaciones CRUD contra la tabla "usuarios".
 */
public class UsuarioDAO {
    // SQL base
    private static final String INSERT_SQL =
        "INSERT INTO usuarios (nombre, apellidos, email, contrasena, rol) VALUES (?, ?, ?, ?, ?)";
    private static final String CHECK_EMAIL_SQL =
        "SELECT id_usuario FROM usuarios WHERE email = ?";

    /**
     * 🔹 Método de Login
     * Verifica si existe un usuario con el email y contraseña dados.
     */
    public Usuario login(String email, String contrasena) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND contrasena = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId_usuario(rs.getInt("id_usuario"));
                    u.setNombre(rs.getString("nombre"));
                    u.setApellidos(rs.getString("apellidos"));
                    u.setEmail(rs.getString("email"));
                    u.setContrasena(rs.getString("contrasena"));
                    u.setRol(rs.getString("rol")); // 👈 importante
                    return u;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al hacer login: " + e.getMessage());
        }
        return null;
    }

    /**
     * Inserta un nuevo usuario en la BD.
     */
    public boolean registrar(Usuario u) {
        // Validación: no permitir emails repetidos
        if (u.getEmail() != null && existeEmail(u.getEmail())) {
            System.out.println("Ya existe un usuario con el email: " + u.getEmail());
            return false;
        }

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContrasena());
            ps.setString(5, u.getRol());

            int filas = ps.executeUpdate();
            return filas == 1;
        } catch (SQLException e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Verifica si un email ya está registrado.
     */
    public boolean existeEmail(String email) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(CHECK_EMAIL_SQL)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Error al verificar email: " + e.getMessage());
            return false;
        }
    }

    /**
     * Lista todos los usuarios de la BD.
     */
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId_usuario(rs.getInt("id_usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setApellidos(rs.getString("apellidos"));
                u.setEmail(rs.getString("email"));
                u.setContrasena(rs.getString("contrasena"));
                u.setRol(rs.getString("rol"));
                lista.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Edita un usuario existente.
     */
    public boolean editar(Usuario u) {
        String sql = "UPDATE usuarios SET nombre=?, apellidos=?, email=?, contrasena=?, rol=? WHERE id_usuario=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, u.getNombre());
            ps.setString(2, u.getApellidos());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getContrasena());
            ps.setString(5, u.getRol());
            ps.setInt(6, u.getId_usuario());

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al editar usuario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un usuario por su ID.
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id_usuario=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene un usuario por su ID.
     */
    public Usuario obtenerPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId_usuario(rs.getInt("id_usuario"));
                    u.setNombre(rs.getString("nombre"));
                    u.setApellidos(rs.getString("apellidos"));
                    u.setEmail(rs.getString("email"));
                    u.setContrasena(rs.getString("contrasena"));
                    u.setRol(rs.getString("rol"));
                    return u;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener usuario por id: " + e.getMessage());
        }
        return null;
    }
}
