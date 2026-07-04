package org.example.Services;

import org.example.Models.Estudiante;

import java.util.List;

public interface IServiceDatos {
    List<Estudiante> listaEstudiantes();
    Estudiante getEstudiante(String codigo);
    void insertarEstudiante(Estudiante estudiante);
    void actualizarEstudiante(Estudiante estudiante);
    void eliminarEstudiante(String codigo);


}
