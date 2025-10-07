/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

import conexion.Conexion;
import java.sql.Connection;

/**
 * Clase de prueba para verificar la conexión a la base de datos.
 * Ejecuta este main para comprobar si la clase Conexion funciona correctamente.
 */
public class TestConexion {
    public static void main(String[] args) {
        // Intentar obtener una conexión desde la clase Conexion
        Connection con = Conexion.getConexion();

        // Validar si la conexión fue exitosa o no
        if (con != null) {
            System.out.println("✔️ La conexión se estableció correctamente.");
        } else {
            System.out.println("⚠️ No se pudo establecer la conexión.");
        }
    }
}
