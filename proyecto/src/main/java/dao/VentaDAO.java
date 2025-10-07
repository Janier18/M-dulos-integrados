/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Venta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla VENTA.
 * Maneja operaciones de listar e insertar ventas.
 * Además, al registrar una venta actualiza automáticamente el inventario.
 */
public class VentaDAO {

    /**
     * ➤ LISTAR ventas
     * Recupera todas las ventas con JOIN para mostrar también
     * el nombre del producto asociado.
     */
    public List<Venta> listar() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT v.id_venta, v.codigo_producto, p.nombre AS nombre_producto, " +
                     "v.id_usuario, v.cantidad, v.valor_total, v.fecha " +
                     "FROM venta v " +
                     "JOIN producto p ON v.codigo_producto = p.codigo_producto " +
                     "ORDER BY v.fecha DESC";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Venta v = new Venta();
                v.setIdVenta(rs.getInt("id_venta"));
                v.setCodigoProducto(rs.getInt("codigo_producto"));
                v.setNombreProducto(rs.getString("nombre_producto")); // Campo extra en el modelo
                v.setIdUsuario(rs.getInt("id_usuario"));
                v.setCantidad(rs.getInt("cantidad"));
                v.setValorTotal(rs.getBigDecimal("valor_total"));
                v.setFecha(rs.getTimestamp("fecha"));

                lista.add(v);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar ventas: " + e.getMessage());
        }
        return lista;
    }

    /**
     * ➤ INSERTAR venta
     * Registra una nueva venta en la BD y descuenta la cantidad del inventario.
     * Se ejecuta dentro de una transacción para asegurar consistencia.
     */
    public boolean insertar(Venta v) {
        String sqlVenta = "INSERT INTO venta (codigo_producto, id_usuario, cantidad, valor_total) VALUES (?, ?, ?, ?)";
        String sqlActualizarInventario =
            "UPDATE inventario i " +
            "JOIN producto p ON p.nombre = i.atributo " +
            "SET i.cantidad_producto = i.cantidad_producto - ? " +
            "WHERE p.codigo_producto = ?";

        try (Connection con = Conexion.getConexion()) {
            con.setAutoCommit(false); // Inicia transacción

            // Insertar venta
            try (PreparedStatement ps = con.prepareStatement(sqlVenta)) {
                ps.setInt(1, v.getCodigoProducto());
                ps.setInt(2, v.getIdUsuario());
                ps.setInt(3, v.getCantidad());
                ps.setBigDecimal(4, v.getValorTotal());
                ps.executeUpdate();
            }

            // Actualizar inventario
            try (PreparedStatement ps2 = con.prepareStatement(sqlActualizarInventario)) {
                ps2.setInt(1, v.getCantidad());
                ps2.setInt(2, v.getCodigoProducto());
                ps2.executeUpdate();
            }

            con.commit(); // Confirma cambios
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar venta: " + e.getMessage());
            return false;
        }
    }
}
