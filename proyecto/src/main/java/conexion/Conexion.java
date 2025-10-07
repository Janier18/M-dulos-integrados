/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase Conexion
 * ------------------
 * Se encarga de centralizar la conexión a la base de datos MySQL.
 */
public class Conexion {
    // Parámetros de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_ventas?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Janier200418*";

    /**
     * Retorna un objeto Connection a la base de datos.
     */
    public static Connection getConexion() {
        Connection con = null;
        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer la conexión
            con = DriverManager.getConnection(URL, USER, PASSWORD);

            // Mensaje de éxito
            System.out.println("✔ Conexión exitosa a la base de datos");
        } catch (ClassNotFoundException | SQLException e) {
            // Mensaje de error
            System.out.println("✖ Error de conexión: " + e.getMessage());
        }
        return con;
    }
}
