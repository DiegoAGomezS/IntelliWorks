package uam.org.Service;

import uam.org.model.Estudiante;

public interface IEstudianteService {
    Double calcularBeca(Estudiante e);
    void enviarCorreo(Estudiante e);
    Estudiante obtenerEstudiante(Estudiante e);
    Estudiante actualizarEstudiante(Estudiante e);
}
