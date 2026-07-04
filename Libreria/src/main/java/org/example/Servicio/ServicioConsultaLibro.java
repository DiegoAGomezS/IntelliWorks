package org.example.Servicio;

import org.example.Model.Libro;

import java.util.List;

public class ServicioConsultaLibro
    implements IServicioConsulta {

    @Override
    public List<Libro> getAll() {
        return List.of();
    }

    @Override
    public Libro get(Integer id) {
        return null;
    }
}
