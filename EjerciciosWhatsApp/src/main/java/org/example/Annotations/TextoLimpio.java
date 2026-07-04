package org.example.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.Validators.TextoLimpioValidator;

import java.lang.annotation.*;

@Constraint(validatedBy = TextoLimpioValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface TextoLimpio {

    String message() default "El texto contiene caracteres inválidos";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}