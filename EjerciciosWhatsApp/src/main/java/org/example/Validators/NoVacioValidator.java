package org.example.Validators;

import org.example.Annotations.NoVacio;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Collection;

public class NoVacioValidator implements ConstraintValidator<NoVacio, Object> {

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {

        // Regla 1: no puede ser null
        if (value == null) {
            return false;
        }

        // Caso String
        if (value instanceof String) {
            return !((String) value).trim().isEmpty();
        }

        // Caso List, Set u otras colecciones
        if (value instanceof Collection) {
            return !((Collection<?>) value).isEmpty();
        }

        // Si llega aquí, el tipo no está soportado
        return false;
    }
}
