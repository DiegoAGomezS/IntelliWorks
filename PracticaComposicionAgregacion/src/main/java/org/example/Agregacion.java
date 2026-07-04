package org.example;

import java.util.ArrayList;
import java.util.List;

public class Agregacion {
    private static Jugador jugador = new Jugador("Norman");
    private static List<Jugador> jugadores = new ArrayList<>();

    public static void main(String[] args) {
        jugadores.add(jugador);
        Equipo equipo = new Equipo(jugadores);
        equipo.MostrarEquipo();
    }
}

class Jugador {
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

class Equipo {
    private List<Jugador> jugadores;

    public Equipo(List<Jugador> jugadores) {
       this. jugadores = jugadores;
    }

    public void MostrarEquipo(){
        this.jugadores.forEach(jugador -> System.out.println(jugador.getNombre()));
    }
}