package org.example;

public class Composicion {
    public static void main(String[] args) {
        Casa casa = new Casa();
        casa.mostrar();
    }

}

class Casa {
    private Habitacion habitacion;

    public Casa() {
        this.habitacion = null;
    }
    public void mostrar() {
        System.out.println("Habitacion" + habitacion.getNombre());
    }
}

class Habitacion {
    private String nombre;

    public Habitacion(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}