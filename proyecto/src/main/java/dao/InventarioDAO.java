/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;     // Clase para obtener la conexión a la BD
import modelo.Inventario;    // Modelo Inventario
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para manejar operaciones CRUD sobre la tabla "inventario".
 */
public class InventarioDAO {

    // Consultas SQL definidas como constantes
    private static final String INSERT_SQL =
            "INSERT INTO inventario (cantidad_producto, atributo) VALUES (?, ?)";
    private static final String SELECT_ALL_SQL =
            "SELECT * FROM inventario";
    private static final String SELECT_BY_ID_SQL =
            "SELECT * FROM inventario WHERE id_inventario = ?";
    private static final String UPDATE_SQL =
            "UPDATE inventario SET cantidad_producto=?, atributo=? WHERE id_inventario=?";
    private static final String DELETE_SQL =
            "DELETE FROM inventario WHERE id_inventario=?";

    /**
     * Lista todos los registros de la tabla inventario.
     * @return lista de objetos Inventario
     */
    public List<Inventario> listar() {
        List<Inventario> lista = new ArrayList<>();
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Inventario inv = new Inventario();
                inv.setId_inventario(rs.getInt("id_inventario"));
                inv.setCantidad_producto(rs.getInt("cantidad_producto"));
                inv.setAtributo(rs.getString("atributo"));
                lista.add(inv);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar inventario: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Inserta un nuevo registro en el inventario.
     * @param inv objeto Inventario con los datos a guardar
     * @return true si se insertó correctamente, false en caso contrario
     */
    public boolean agregar(Inventario inv) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, inv.getCantidad_producto());
            ps.setString(2, inv.getAtributo());

            return ps.executeUpdate() == 1; // devuelve true si se insertó una fila
        } catch (SQLException e) {
            System.out.println("Error al agregar inventario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene un registro de inventario según su ID.
     * @param id identificador único del inventario
     * @return objeto Inventario si existe, null si no
     */
    public Inventario obtenerPorId(int id) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Inventario inv = new Inventario();
                    inv.setId_inventario(rs.getInt("id_inventario"));
                    inv.setCantidad_producto(rs.getInt("cantidad_producto"));
                    inv.setAtributo(rs.getString("atributo"));
                    return inv;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener inventario: " + e.getMessage());
        }
        return null;
    }

    /**
     * Actualiza un registro de inventario.
     * @param inv objeto Inventario con los datos actualizados
     * @return true si la actualización fue exitosa, false si no
     */
    public boolean editar(Inventario inv) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {

            ps.setInt(1, inv.getCantidad_producto());
            ps.setString(2, inv.getAtributo());
            ps.setInt(3, inv.getId_inventario());

            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al editar inventario: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un registro de inventario según su ID.
     * @param id identificador del inventario
     * @return true si se eliminó, false si no
     */
    public boolean eliminar(int id) {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.out.println("Error al eliminar inventario: " + e.getMessage());
            return false;
        }
    }
}
