package org.example.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.Validators.EmailSimpleValidator;

import java.lang.annotation.*;

@Constraint(validatedBy = EmailSimpleValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface EmailSimple {

    String message() default "El email no es válido";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
