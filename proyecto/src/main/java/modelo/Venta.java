/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Modelo Venta
 * Representa una transacción de venta realizada en el sistema.
 */
public class Venta {
    private int idVenta;              // ID único de la venta
    private int codigoProducto;       // Código del producto vendido
    private String nombreProducto;    // Nombre del producto (campo adicional)
    private int idUsuario;            // ID del usuario que realizó la venta
    private int cantidad;             // Cantidad de productos vendidos
    private BigDecimal valorTotal;    // Valor total de la venta
    private Timestamp fecha;          // Fecha y hora de la venta

    // Constructor vacío (necesario para frameworks, JSP, etc.)
    public Venta() {}

    // Constructor con parámetros
    public Venta(int idVenta, int codigoProducto, String nombreProducto,
                 int idUsuario, int cantidad, BigDecimal valorTotal, Timestamp fecha) {
        this.idVenta = idVenta;
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.idUsuario = idUsuario;
        this.cantidad = cantidad;
        this.valorTotal = valorTotal;
        this.fecha = fecha;
    }

    // Getters y Setters
    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public int getCodigoProducto() {
        return codigoProducto;
    }

    public void setCodigoProducto(int codigoProducto) {
        this.codigoProducto = codigoProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }
}
