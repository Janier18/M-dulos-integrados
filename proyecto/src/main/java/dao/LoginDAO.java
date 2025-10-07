/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;   // Clase para obtener la conexión a la base de datos
import modelo.Usuario;      // Modelo Usuario
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * DAO encargado de la autenticación de usuarios en el sistema.
 */
public class LoginDAO {

    /**
     * Valida si existe un usuario con el email y la contraseña proporcionados.
     *
     * @param email correo electrónico ingresado
     * @param contrasena contraseña ingresada
     * @return un objeto Usuario si las credenciales son correctas, o null si no existe
     */
    public Usuario validarUsuario(String email, String contrasena) {
        Usuario usuario = null;

        String sql = "SELECT * FROM usuarios WHERE email=? AND contrasena=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Se pasan los parámetros al query
            ps.setString(1, email);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Si encuentra un registro, construimos el objeto Usuario
                    usuario = new Usuario();
                    usuario.setId_usuario(rs.getInt("id_usuario"));
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setApellidos(rs.getString("apellidos"));
                    usuario.setEmail(rs.getString("email"));
                    usuario.setContrasena(rs.getString("contrasena"));
                    // 🚨 En un entorno real, nunca deberías guardar/retornar la contraseña tal cual.
                }
            }
        } catch (Exception e) {
            System.out.println("Error en LoginDAO: " + e.getMessage());
        }
        return usuario;
    }
}
