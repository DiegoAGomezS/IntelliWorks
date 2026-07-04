package org.example.Models;

public class Estudiante {
    private String codigo;
    private String nombre;
    private float promedio;
    private String carrera;

    // Constructor
    public Estudiante(String codigo, String nombre, float promedio, String carrera) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.promedio = promedio;
        this.carrera = carrera;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public float getPromedio() { return promedio; }
    public String getCarrera() { return carrera; }

    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Promedio: %.2f | Carrera: %s",
                codigo, nombre, promedio, carrera);
    }
}
