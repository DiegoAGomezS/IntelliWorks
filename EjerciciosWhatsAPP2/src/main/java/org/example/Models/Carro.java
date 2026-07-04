package org.example.Models;

public class Carro extends Vehiculo {

    public Carro(String marca, int velocidad) {
        super(marca, velocidad);
    }

    @Override
    public void mover() {
        System.out.println("El carro " + getMarca() + "Se ha encendido.");
    }

    @Override
    public void encender() {
        System.out.println("El carro se mueve a " + getVelocidad() + " km/h.");
    }
}