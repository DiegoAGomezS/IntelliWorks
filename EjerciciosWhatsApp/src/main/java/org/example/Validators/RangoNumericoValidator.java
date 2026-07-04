package org.example.Validators;

import org.example.Annotations.RangoNumerico;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RangoNumericoValidator implements ConstraintValidator<RangoNumerico, Integer> {

    private int min;
    private int max;

    @Override
    public void initialize(RangoNumerico constraintAnnotation) {
        // Se ejecuta una sola vez al iniciar el validador
        this.min = constraintAnnotation.min();
        this.max = constraintAnnotation.max();
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {

        // Si es null, se considera válido (otra anotación debería validar null)
        if (value == null) {
            return true;
        }

        return value >= min && value <= max;
    }
}