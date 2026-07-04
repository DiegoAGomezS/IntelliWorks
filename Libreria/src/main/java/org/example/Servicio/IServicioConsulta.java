package org.example.Servicio;

import org.example.Model.Libro;

import java.util.List;


public interface IServicioConsulta {

    List<Libro> getAll();
    Libro get(Integer id);

}
