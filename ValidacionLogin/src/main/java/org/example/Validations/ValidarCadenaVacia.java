package org.example.Validations;

public class ValidarCadenaVacia implements jakarta.validation.ConstraintValidator<org.example.Anotacion.CadenaVacía, String> {

    @Override
    public void initialize(org.example.Anotaciones.CadenaVacía constraintAnnotation) {
    }

    @Override
    public boolean isValid(String value, jakarta.validation.ConstraintValidatorContext context) {

        return value != null && !value.trim().isEmpty();
    }
}
