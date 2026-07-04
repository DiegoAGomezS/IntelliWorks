package uam.org.Service;

import uam.org.model.Estudiante;

public interface IEstudianteServiceDB {
    Estudiante insertarEstudiante(Estudiante e);
    void eliminarEstudiante(Estudiante e);
    Estudiante obtenerEstudiante(Estudiante e);
    Estudiante actualizarEstudiante(Estudiante e);

}
