package org.example.Models;

import org.example.Interfaces.Prestable;
import org.example.Services.BibliotecaService;

public class Libro extends Material implements Prestable {

    public Libro(int codigo, String titulo, int anioPublicacion) {
        super(codigo, titulo, anioPublicacion);
    }


    @Override
    public void prestar() {

    }

    @Override
    public void devolver() {

    }

    @Override
    public boolean estaPrestado() {
        return false;
    }
}
