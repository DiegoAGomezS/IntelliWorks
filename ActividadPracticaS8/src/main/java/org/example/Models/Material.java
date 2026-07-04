package org.example.Models;

import org.example.Annotations.AnioValido;

public abstract class Material {
    private int Codigo;
    private String Titulo;
    @AnioValido
    private int AnioPublicacion;

    public Material(int codigo, String titulo, int anioPublicacion) {
        Codigo = codigo;
        Titulo = titulo;
        AnioPublicacion = anioPublicacion;
    }

    public int getCodigo() {
        return Codigo;
    }

    public void setCodigo(int codigo) {
        Codigo = codigo;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public int getAnioPublicacion() {
        return AnioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        AnioPublicacion = anioPublicacion;
    }
}
