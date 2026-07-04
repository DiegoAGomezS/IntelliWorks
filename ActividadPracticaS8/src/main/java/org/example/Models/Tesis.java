package org.example.Models;

import org.example.Interfaces.Prestable;

public class Tesis extends Material implements Prestable {
    public Tesis(int codigo, String titulo, int anioPublicacion) {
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
