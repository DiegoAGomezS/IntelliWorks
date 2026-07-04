package org.example.anotaciones;

import jakarta.validation.Constraint;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Payload;
import org.example.Validators.ValidarNumeroMinimo;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = ValidarNumeroMinimo.class)
public @interface NumeroMinimo {
    String message() default "El numero mínimo debe ser mayor";
    int minimo() default 0;
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
