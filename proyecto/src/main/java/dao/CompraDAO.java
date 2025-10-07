/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;   // Clase que gestiona la conexión a la BD
import modelo.Compra;      // Modelo que representa una compra
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para manejar las operaciones CRUD
 * relacionadas con la tabla "compras" en la base de datos.
 */
public class CompraDAO {
    private Connection con;  // Conexión a la base de datos

    /**
     * Constructor: inicializa la conexión usando la clase Conexion.
     */
    public CompraDAO() {
        con = Conexion.getConexion();
    }

    /**
     * Inserta una nueva compra en la base de datos.
     * @param compra objeto Compra con los datos a guardar
     */
    public void insertar(Compra compra) {
        String sql = "INSERT INTO compras (codigo_producto, cantidad, precio, total) VALUES (?, ?, ?, ?)";
        try {
            // Usamos PreparedStatement para evitar SQL Injection
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, compra.getCodigoProducto());   // código del producto
            ps.setInt(2, compra.getCantidad());         // cantidad comprada
            ps.setBigDecimal(3, compra.getPrecio());    // precio unitario
            ps.setBigDecimal(4, compra.getTotal());     // total (precio * cantidad)
            ps.executeUpdate(); // ejecuta la inserción
        } catch (SQLException e) {
            e.printStackTrace(); // imprime error en consola (puedes mejorarlo con logs)
        }
    }

    /**
     * Obtiene todas las compras desde la base de datos.
     * @return lista de objetos Compra
     */
    public List<Compra> listar() {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT * FROM compras ORDER BY fecha DESC"; // ordena de la más reciente a la más antigua
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Crear objeto Compra y llenarlo con los datos de cada fila
                Compra c = new Compra();
                c.setIdCompra(rs.getInt("id_compra"));
                c.setCodigoProducto(rs.getInt("codigo_producto"));
                c.setCantidad(rs.getInt("cantidad"));
                c.setPrecio(rs.getBigDecimal("precio"));
                c.setTotal(rs.getBigDecimal("total"));
                c.setFecha(rs.getTimestamp("fecha")); // fecha de la compra
                lista.add(c); // añadir a la lista
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista; // devuelve todas las compras encontradas
    }
}
