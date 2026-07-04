package org.example.Models;

import java.util.Date;

public class MovimientoInventario {
    private int idMovimiento;
    private String tipo; // "entrada" o "salida"
    private int cantidad;
    private Date fecha;
    private Producto producto;

    public MovimientoInventario(int idMovimiento, String tipo, int cantidad, Producto producto) {
        this.idMovimiento = idMovimiento;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.producto = producto;
        this.fecha = new Date();
    }

    public void registrarMovimiento() {
        if (tipo.equalsIgnoreCase("entrada")) {
            producto.actualizarStock(cantidad);
        } else if (tipo.equalsIgnoreCase("salida")) {
            producto.actualizarStock(-cantidad);
        }

        System.out.println("Movimiento registrado: " + tipo + " de " + cantidad + " unidades.");
    }
}
