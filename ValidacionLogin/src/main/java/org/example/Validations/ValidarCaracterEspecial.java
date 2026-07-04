package org.example.Validations;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.Anotaciones.CaracterEspecial;

public class ValidarCaracterEspecial {
    @Override
    public void initialize(CaracterEspecial constraintAnnotation) {
        // No se necesita inicialización adicional
    }
    private static final String SPECIAL_CHARS_REGEX = ".*[!@#$%^&*(),.?\":{}|<>].*";

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isEmpty()) {
            return true;
        }
        // Verificar si el valor contiene al menos un caracter especial
        return value.matches(SPECIAL_CHARS_REGEX);
    }
}
