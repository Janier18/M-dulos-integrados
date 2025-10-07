/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

import modelo.Usuario;

/**
 * Clase de prueba para verificar el modelo Usuario.
 * Se crean instancias, se imprimen y se prueban los getters.
 */
public class TestUsuario {
    public static void main(String[] args) {
        // Crear un usuario de prueba con el constructor sin id
        Usuario u = new Usuario("Janier", "Suarez", "suarezjanier2004@gmail.com", "miPass123", "USUARIO");

        // Imprimir el objeto completo (usa el método toString de Usuario)
        System.out.println(u);

        // Probar getters individualmente
        System.out.println("Nombre: " + u.getNombre());
        System.out.println("Apellidos: " + u.getApellidos());
        System.out.println("Email: " + u.getEmail());
        System.out.println("Contraseña: " + u.getContrasena());
    }
}
