package org.example.Services;

import org.example.Models.Estudiante;
import java.util.List;

public interface IEstudiantesService {
    void guardarEstudiante(Estudiante estudiante);
    List<Estudiante> obtenerTodos();
    List<Estudiante> obtenerPorEstado(boolean aprobado);
}
