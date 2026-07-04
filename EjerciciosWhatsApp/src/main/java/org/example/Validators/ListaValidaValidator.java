package org.example.Validators;

import org.example.Annotations.ListaValida;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;
import java.util.Objects;

public class ListaValidaValidator implements ConstraintValidator<ListaValida, List<?>> {

    @Override
    public boolean isValid(List<?> lista, ConstraintValidatorContext context) {

        // Si es null, se considera inválida (según el enunciado)
        if (lista == null) {
            return false;
        }

        // No puede estar vacía
        if (lista.isEmpty()) {
            return false;
        }

        // No puede contener valores null
        if (lista.stream().anyMatch(Objects::isNull)) {
            return false;
        }

        // No puede tener duplicados
        long cantidadOriginal = lista.size();
        long cantidadSinDuplicados = lista.stream().distinct().count();

        return cantidadOriginal == cantidadSinDuplicados;
    }
}
