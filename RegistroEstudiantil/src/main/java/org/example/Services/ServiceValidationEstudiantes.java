package org.example.Services;

import org.example.Exception.RegistroException;
import org.example.Models.Estudiante;

import java.util.regex.Pattern;

public class ServiceValidationEstudiantes {

    public static void validacionEstudiante(Estudiante estudiante) throws RegistroException
    {
        final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        final Pattern pattern = Pattern.compile(EMAIL_REGEX);

        if (estudiante.getNombre().isBlank() || estudiante.getNombre().isEmpty()) {
            throw new RegistroException("El nombre es requerido");
        }
        if (estudiante.getApellido().isBlank() || estudiante.getApellido().isEmpty()) {
            throw new RegistroException("El apellido es requerido");
        }
        if (estudiante.getEdad() < 0) {
            throw new RegistroException("La edad debe ser mayor a 0");
        }
        if (!pattern.matcher(estudiante.getEmail()).matches()) {
            throw new RegistroException("El email no tiene el formato correct");
        }
    }
}
