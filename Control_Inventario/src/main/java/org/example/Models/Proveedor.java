package org.example.Models;

public class Proveedor {
    private int idProveedor;
    private String nombre;
    private String telefono;

    public Proveedor(int idProveedor, String nombre, String telefono) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public void suministrarProducto(Producto p, int cantidad) {
        p.actualizarStock(cantidad);
        System.out.println("Proveedor " + nombre + " suministró " + cantidad + " unidades.");
    }
}
