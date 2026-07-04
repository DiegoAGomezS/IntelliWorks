package org.example.Services;

import org.example.Models.Estudiante;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EstudiantesService implements IEstudiantesService {
    // Simulación de persistencia en memoria
    private List<Estudiante> repositorio = new ArrayList<>();

    @Override
    public void guardarEstudiante(Estudiante estudiante) {
        repositorio.add(estudiante);
    }

    @Override
    public List<Estudiante> obtenerTodos() {
        return repositorio;
    }

    @Override
    public List<Estudiante> obtenerPorEstado(boolean aprobado) {
        return repositorio.stream()
                .filter(e -> aprobado ? e.getPromedio() >= 60 : e.getPromedio() < 60)
                .collect(Collectors.toList());
    }
}
