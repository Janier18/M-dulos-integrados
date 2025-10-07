/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para la tabla PRODUCTO.
 * Contiene los métodos CRUD: listar, agregar, obtenerPorId, editar y eliminar.
 */
public class ProductoDAO {

    // Consultas SQL basadas en la tabla producto
    private static final String INSERT_SQL =
            "INSERT INTO producto (nombre, categoria, precio) VALUES (?, ?, ?)";
    private static final String SELECT_ALL_SQL =
            "SELECT * FROM producto";
    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM producto WHERE codigo_producto = ?";
    private static final String UPDATE_SQL =
            "UPDATE producto SET nombre=?, categoria=?, precio=? WHERE codigo_producto=?";
    private static final String DELETE_SQL =
            "DELETE FROM producto WHERE codigo_producto=?";

    /**
     * ➤ LISTAR productos
     * Recupera todos los registros de la tabla producto.
     */
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setCodigo_producto(rs.getInt("codigo_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setCategoria(rs.getString("categoria"));
                p.setPrecio(rs.getDouble("precio"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    /**
     * ➤ AGREGAR producto
     * Inserta un nuevo producto en la BD.
     */
    public boolean agregar(Producto p) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCategoria());
            ps.setDouble(3, p.getPrecio());

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("❌ Error al agregar producto: " + e.getMessage());
            return false;
        }
    }

    /**
     * ➤ OBTENER producto por ID
     * Busca un producto en la BD usando su código.
     */
    public Producto obtenerPorId(int id) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Producto p = new Producto();
                    p.setCodigo_producto(rs.getInt("codigo_producto"));
                    p.setNombre(rs.getString("nombre"));
                    p.setCategoria(rs.getString("categoria"));
                    p.setPrecio(rs.getDouble("precio"));
                    return p;
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al obtener producto: " + e.getMessage());
        }
        return null;
    }

    /**
     * ➤ EDITAR producto
     * Actualiza los datos de un producto existente.
     */
    public boolean editar(Producto p) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCategoria());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getCodigo_producto());

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("❌ Error al editar producto: " + e.getMessage());
            return false;
        }
    }

    /**
     * ➤ ELIMINAR producto
     * Borra un producto de la BD usando su código.
     */
    public boolean eliminar(int id) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
}
