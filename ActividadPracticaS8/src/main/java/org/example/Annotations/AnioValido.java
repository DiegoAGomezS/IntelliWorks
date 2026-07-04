package org.example.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;
import org.example.Validators.AnioPublicacionValidator;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = AnioPublicacionValidator.class)
public @interface AnioValido {

    String message() default "El año de publicación no es válido";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
