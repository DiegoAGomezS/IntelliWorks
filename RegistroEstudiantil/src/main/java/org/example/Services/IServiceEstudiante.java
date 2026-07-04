package org.example.Services;
import org.example.Exception.RegistroException;
import org.example.Models.Estudiante;

public interface IServiceEstudiante {
    Estudiante getEstudiante(Integer id) throws RegistroException;
    void addEstudiante(Estudiante estudiante) throws RegistroException;
    void removeEstudiante(Estudiante estudiante) throws RegistroException;
    void updateEstudiante(Estudiante estudiante) throws RegistroException;
}
