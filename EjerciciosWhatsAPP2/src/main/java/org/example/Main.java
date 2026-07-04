package org.example;

import org.example.Models.Carro;
import org.example.Models.Vehiculo;
import org.example.Models.Moto;
import org.example.Models.Camion;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = {
                new Carro("Toyota", 120),
                new Moto("Yamaha", 90),
                new Camion("Volvo", 80)
        };

        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.encender();
            vehiculo.mover();
            System.out.println();
        }
    }
}