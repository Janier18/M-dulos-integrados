/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

import modelo.Usuario;
import modelo.UsuarioDAO;

/**
 * Clase de prueba para verificar el funcionamiento de UsuarioDAO.
 * Inserta un usuario en la base de datos usando el método registrar().
 */
public class TestUsuarioDAO {
    public static void main(String[] args) {
        // Crear un usuario de prueba
        Usuario u = new Usuario("Prueba", "DAO", "prueba.dao@example.com", "miPassPrueba123", "USUARIO");

        // Instanciar DAO
        UsuarioDAO dao = new UsuarioDAO();

        // Intentar registrar el usuario
        boolean ok = dao.registrar(u);

        // Mostrar resultado
        if (ok) {
            System.out.println("✔ Usuario registrado correctamente");
        } else {
            System.out.println("✖ Falló el registro (revisa la consola para detalles)");
        }
    }
}
