package org.example.Validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.Annotations.AnioValido;

import java.time.Year;

public class AnioPublicacionValidator implements ConstraintValidator<AnioValido, Integer> {

    @Override
    public void initialize(AnioValido constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {

        if (value == null) {
            return false;
        }

        int anioActual = Year.now().getValue();

        return value >= 1900 && value <= anioActual;
    }
}