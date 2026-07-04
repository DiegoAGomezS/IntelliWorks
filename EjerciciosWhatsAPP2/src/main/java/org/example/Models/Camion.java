package org.example.Models;

public class Camion extends Vehiculo {
    public Camion(String marca, int velocidad) {
        super(marca, velocidad);
    }

    @Override
    public void mover() {
        System.out.println("El camión " + getMarca() + "Se ha encendido.");
    }

    @Override
    public void encender() {
        System.out.println("El camión se mueve a " + getVelocidad() + " km/h.");
    }
}
