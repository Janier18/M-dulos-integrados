/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;   // Clase que maneja la conexión a la BD
import modelo.Devolucion;  // Modelo que representa una devolución

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para manejar operaciones CRUD
 * relacionadas con la tabla "devolucion" en la base de datos.
 */
public class DevolucionDAO {

    /**
     * Inserta una devolución en la BD.
     * @param d objeto Devolucion con los datos a registrar
     * @return true si la inserción fue exitosa, false si ocurrió un error
     */
    public boolean insertar(Devolucion d) {
        String sql = "INSERT INTO devolucion (cantidad_devuelta, motivo, fecha) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, d.getCantidadDevuelta());  // cantidad devuelta
            ps.setString(2, d.getMotivo());         // motivo de la devolución

            // Manejo de la fecha: la tabla usa DATE, el modelo usa Timestamp
            java.sql.Date fechaSql;
            if (d.getFecha() != null) {
                fechaSql = new java.sql.Date(d.getFecha().getTime()); // conversión
            } else {
                fechaSql = new java.sql.Date(System.currentTimeMillis()); // si no hay fecha, se usa la actual
            }
            ps.setDate(3, fechaSql);

            ps.executeUpdate(); // ejecutar inserción
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Devuelve una lista con todas las devoluciones registradas.
     * @return lista de devoluciones
     */
    public List<Devolucion> listar() {
        List<Devolucion> lista = new ArrayList<>();
        String sql = "SELECT id_devolucion, cantidad_devuelta, motivo, fecha FROM devolucion ORDER BY id_devolucion DESC";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Devolucion d = new Devolucion();
                d.setIdDevolucion(rs.getInt("id_devolucion"));
                d.setCantidadDevuelta(rs.getInt("cantidad_devuelta"));
                d.setMotivo(rs.getString("motivo"));

                // Conversión de fecha de SQL a Timestamp
                java.sql.Date fechaSql = rs.getDate("fecha");
                if (fechaSql != null) {
                    d.setFecha(new java.sql.Timestamp(fechaSql.getTime()));
                } else {
                    d.setFecha(null);
                }

                lista.add(d); // agregar a la lista
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Busca una devolución específica por ID.
     * @param id identificador de la devolución
     * @return objeto Devolucion si se encuentra, null si no
     */
    public Devolucion obtenerPorId(int id) {
        String sql = "SELECT id_devolucion, cantidad_devuelta, motivo, fecha FROM devolucion WHERE id_devolucion = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Devolucion d = new Devolucion();
                    d.setIdDevolucion(rs.getInt("id_devolucion"));
                    d.setCantidadDevuelta(rs.getInt("cantidad_devuelta"));
                    d.setMotivo(rs.getString("motivo"));

                    java.sql.Date fechaSql = rs.getDate("fecha");
                    if (fechaSql != null) {
                        d.setFecha(new java.sql.Timestamp(fechaSql.getTime()));
                    }
                    return d;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // no encontrado
    }

    /**
     * Elimina una devolución de la BD.
     * @param id identificador de la devolución a eliminar
     * @return true si se eliminó correctamente, false si ocurrió un error
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM devolucion WHERE id_devolucion = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate(); // ejecutar borrado
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
