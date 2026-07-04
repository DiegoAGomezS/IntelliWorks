package org.example.Models;

public class Moto extends Vehiculo {
    public Moto(String marca, int velocidad) {
        super(marca, velocidad);
    }

    @Override
    public void mover() {
        System.out.println("La moto " + getMarca() + "Se ha encendido.");
    }

    @Override
    public void encender() {
        System.out.println("La moto se mueve a " + getVelocidad() + " km/h.");
    }
}