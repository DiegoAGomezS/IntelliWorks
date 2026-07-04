package org.example.Validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.anotaciones.NumeroMinimo;

public class ValidarNumeroMinimo implements ConstraintValidator <NumeroMinimo, Integer> {
    private int minimo;

    @Override
    public void initialize(NumeroMinimo constraintAnnotation) {
        this.minimo = constraintAnnotation.minimo();
    }

    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value < minimo) {
            return false;
        }
        return true;
    }
}
