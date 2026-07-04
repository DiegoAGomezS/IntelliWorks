package org.example.Models;

public class Producto {
    private int idProducto;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int idProducto, String nombre, double precio, int stock) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public void actualizarStock(int cantidad) {
        this.stock += cantidad;
    }

    public String obtenerInfo() {
        return "ID: " + idProducto + ", Nombre: " + nombre +
                ", Precio: " + precio + ", Stock: " + stock;
    }

    public int getIdProducto() {
        return idProducto;
    }
}
