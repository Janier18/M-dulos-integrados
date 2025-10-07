/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Timestamp;

/**
 * Modelo DEVOLUCION
 * Representa una devolución de productos en el sistema.
 */
public class Devolucion {
    private int idDevolucion;       // Identificador de la devolución
    private int cantidadDevuelta;   // Cantidad devuelta
    private String motivo;          // Motivo de la devolución
    private Timestamp fecha;        // Fecha en que se registró la devolución

    // Getters y Setters
    public int getIdDevolucion() {
        return idDevolucion;
    }
    public void setIdDevolucion(int idDevolucion) {
        this.idDevolucion = idDevolucion;
    }

    public int getCantidadDevuelta() {
        return cantidadDevuelta;
    }
    public void setCantidadDevuelta(int cantidadDevuelta) {
        this.cantidadDevuelta = cantidadDevuelta;
    }

    public String getMotivo() {
        return motivo;
    }
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Timestamp getFecha() {
        return fecha;
    }
    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }
}
