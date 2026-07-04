package org.example.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.Validators.NoVacioValidator;

import java.lang.annotation.*;

@Constraint(validatedBy = NoVacioValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface NoVacio {

    String message() default "El campo no puede ser null ni vacío";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}