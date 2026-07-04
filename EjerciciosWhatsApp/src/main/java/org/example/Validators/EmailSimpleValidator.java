package org.example.Validators;

import org.example.Annotations.EmailSimple;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmailSimpleValidator implements ConstraintValidator<EmailSimple, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        // Si es null, se considera válido (otra anotación lo valida)
        if (value == null) {
            return true;
        }

        // Validación simple sin regex
        return value.contains("@") && value.contains(".");
    }
}
