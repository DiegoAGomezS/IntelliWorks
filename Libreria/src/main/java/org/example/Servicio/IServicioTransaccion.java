package org.example.Servicio;

import org.example.Model.Libro;

public interface IServicioTransaccion {

    Libro insertarLibro(Libro libro);
    Libro actualizarLibro(Libro libro);
    void eliminarLibro(Libro libro);


}
