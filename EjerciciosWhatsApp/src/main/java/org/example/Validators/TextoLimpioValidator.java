package org.example.Validators;

import org.example.Annotations.TextoLimpio;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class TextoLimpioValidator implements ConstraintValidator<TextoLimpio, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        // Se considera válido si es null (otras anotaciones también pueden manejar eso)
        if (value == null) {
            return true;
        }

        // Recorre cada carácter
        for (char c : value.toCharArray()) {

            // Permite solo letras y espacios
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }

        return true;
    }
}
