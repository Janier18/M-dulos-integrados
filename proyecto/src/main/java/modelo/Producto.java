/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * Modelo PRODUCTO
 * Representa un producto dentro del sistema de ventas.
 */
public class Producto {
    private int codigo_producto;   // Identificador único del producto
    private String nombre;         // Nombre del producto
    private String categoria;      // Categoría a la que pertenece
    private double precio;         // Precio unitario

    // 🔹 Constructor vacío (necesario para JSP/Servlets y frameworks)
    public Producto() {
    }

    // 🔹 Constructor con parámetros
    public Producto(int codigo_producto, String nombre, String categoria, double precio) {
        this.codigo_producto = codigo_producto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    // Getters y Setters
    public int getCodigo_producto() {
        return codigo_producto;
    }
    public void setCodigo_producto(int codigo_producto) {
        this.codigo_producto = codigo_producto;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // 🔹 Para depuración rápida en consola
    @Override
    public String toString() {
        return "Producto{" +
                "codigo_producto=" + codigo_producto +
                ", nombre='" + nombre + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precio=" + precio +
                '}';
    }
}
