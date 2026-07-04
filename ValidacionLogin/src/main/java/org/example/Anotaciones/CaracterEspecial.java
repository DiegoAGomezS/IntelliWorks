package org.example.Anotaciones;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.Validations.ValidarCaracterEspecial;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = ValidarCaracterEspecial.class)
public @interface CaracterEspecial {
    String message() default "El campo debe contener al menos un caracter especial";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
