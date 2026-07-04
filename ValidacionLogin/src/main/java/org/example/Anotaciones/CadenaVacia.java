package org.example.Anotaciones;

import jakarta.validation.Constraint;
import org.example.Validations.ValidarCadenaVacia;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = ValidarCadenaVacia.class)
public @interface CadenaVacia {
    String message() default "La cadena no puede estar vacía";
    Class<?>[] groups() default {};
    Class<? extends jakarta.validation.Payload>[] payload() default {};
}
