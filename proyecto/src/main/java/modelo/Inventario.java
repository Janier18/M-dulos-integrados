/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * Modelo INVENTARIO
 * Representa los productos almacenados en el inventario.
 */
public class Inventario {
    private int id_inventario;        // Identificador del inventario
    private int cantidad_producto;    // Cantidad disponible del producto
    private String atributo;          // Atributo (puede ser el nombre, descripción u otra característica)

    // Getters y Setters
    public int getId_inventario() {
        return id_inventario;
    }
    public void setId_inventario(int id_inventario) {
        this.id_inventario = id_inventario;
    }

    public int getCantidad_producto() {
        return cantidad_producto;
    }
    public void setCantidad_producto(int cantidad_producto) {
        this.cantidad_producto = cantidad_producto;
    }

    public String getAtributo() {
        return atributo;
    }
    public void setAtributo(String atributo) {
        this.atributo = atributo;
    }
}
