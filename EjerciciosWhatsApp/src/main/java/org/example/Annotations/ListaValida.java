package org.example.Annotations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.Validators.ListaValidaValidator;

import java.lang.annotation.*;

@Constraint(validatedBy = ListaValidaValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ListaValida {

    String message() default "La lista es inválida";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
