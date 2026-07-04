package org.example.Models;

public abstract class Estudiante {
    private String codigo;
    private String nombre;
    private Float promedio;

    public Estudiante(String codigo, String nombre, Float promedio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.promedio = promedio;
    }



    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Float getPromedio() {
        return promedio;
    }

    public void setPromedio(Float promedio) {
        this.promedio = promedio;
    }
}
