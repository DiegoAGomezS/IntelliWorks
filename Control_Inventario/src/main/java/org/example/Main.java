package org.example;

import org.example.Models.Inventario;
import org.example.Models.Producto;
import org.example.Models.Proveedor;
import org.example.Models.MovimientoInventario;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            Inventario inventario = new Inventario();

            Producto p1 = new Producto(1, "Martillo", 10.5, 20);
            Producto p2 = new Producto(2, "Destornillador", 5.0, 15);

            inventario.agregarProducto(p1);
            inventario.agregarProducto(p2);

            Proveedor proveedor = new Proveedor(1, "Proveedor A", "12345678");

            proveedor.suministrarProducto(p1, 10);

            MovimientoInventario mov1 = new MovimientoInventario(1, "salida", 5, p1);
            mov1.registrarMovimiento();

            System.out.println(p1.obtenerInfo());
        }
}