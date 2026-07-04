package org.example.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.Validators.RangoNumericoValidator;

import java.lang.annotation.*;

@Constraint(validatedBy = RangoNumericoValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RangoNumerico {
    int min();
    int max();

    String message() default "El valor está fuera del rango permitido";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
