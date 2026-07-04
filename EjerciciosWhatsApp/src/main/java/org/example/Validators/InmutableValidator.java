package org.example.Validators;

import org.example.Annotations.Inmutable;
import org.example.Exceptions.CampoInmutableModificadoException;

import java.lang.reflect.Field;
import java.util.Objects;

public class InmutableValidator {

    public static void validar(Object original, Object modificado) {

        // Verifica que los objetos no sean nulos
        if (original == null || modificado == null) {
            throw new IllegalArgumentException("Los objetos a comparar no pueden ser null");
        }

        // Verifica que ambos objetos sean del mismo tipo
        if (!original.getClass().equals(modificado.getClass())) {
            throw new IllegalArgumentException("Los objetos deben ser del mismo tipo");
        }

        Class<?> clase = original.getClass();

        // Recorre todos los campos de la clase usando Reflection
        for (Field campo : clase.getDeclaredFields()) {

            // Filtra únicamente los campos anotados con @Inmutable
            if (campo.isAnnotationPresent(Inmutable.class)) {

                campo.setAccessible(true); // Permite acceder a campos privados

                try {
                    Object valorOriginal = campo.get(original);
                    Object valorModificado = campo.get(modificado);

                    // Compara valores considerando posibles nulls
                    if (!Objects.equals(valorOriginal, valorModificado)) {

                        String mensaje = "El campo inmutable '" + campo.getName() +
                                "' fue modificado. Valor original: " + valorOriginal +
                                ", valor nuevo: " + valorModificado;

                        // Lanza excepción personalizada indicando el cambio indebido
                        throw new CampoInmutableModificadoException(mensaje, null);
                    }

                } catch (IllegalAccessException e) {

                    String mensaje = "No se pudo acceder al campo '" + campo.getName() + "' mediante reflexión";

                    // Propaga el error incluyendo la causa original
                    throw new CampoInmutableModificadoException(mensaje, e);
                }
            }
        }
    }
}