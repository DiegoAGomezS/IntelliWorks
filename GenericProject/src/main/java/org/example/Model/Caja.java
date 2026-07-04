package org.example.Model;

public class Caja<T> {

    private T contenido;

    public void guardar(T contenido) {
        this.contenido = contenido;
    }

    public T getContenido() {
        return contenido;
    }

}
