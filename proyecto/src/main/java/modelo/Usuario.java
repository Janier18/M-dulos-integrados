/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.Serializable;

/**
 * Modelo USUARIO
 * Representa a un usuario del sistema (empleado o administrador).
 */
public class Usuario implements Serializable {
    private int id_usuario;     // Identificador único del usuario
    private String nombre;      // Nombre del usuario
    private String apellidos;   // Apellidos del usuario
    private String email;       // Correo electrónico
    private String contrasena;  // Contraseña de acceso
    private String rol;         // Rol dentro del sistema (ej: ADMIN, EMPLEADO)

    // Constructor vacío
    public Usuario() {}

    // Constructor sin id (para crear un nuevo usuario antes de persistir)
    public Usuario(String nombre, String apellidos, String email, String contrasena, String rol) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    // Constructor completo (con id)
    public Usuario(int id_usuario, String nombre, String apellidos, String email, String contrasena, String rol) {
        this.id_usuario = id_usuario;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    // Getters y Setters
    public int getId_usuario() { return id_usuario; }
    public void setId_usuario(int id_usuario) { this.id_usuario = id_usuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    // Para depuración rápida
    @Override
    public String toString() {
        return "Usuario{" +
                "id_usuario=" + id_usuario +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", email='" + email + '\'' +
                ", rol='" + rol + '\'' +
                '}';
    }
}
