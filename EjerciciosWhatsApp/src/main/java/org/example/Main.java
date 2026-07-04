package org.example;

import jakarta.validation.*;
import org.example.Models.Usuario;
import org.example.Validators.InmutableValidator;
import org.example.Exceptions.CampoInmutableModificadoException;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        // =========================
        // CASO 1: TODO CORRECTO
        // =========================
        System.out.println("CASO 1: Todo válido");

        Usuario caso1 = new Usuario(
                1,
                "Juan Perez",
                Arrays.asList("ADMIN", "USER"),
                30,
                "juan@email.com"
        );

        validarBean(validator, caso1);

        // =========================
        // CASO 2: @Inmutable
        // =========================
        System.out.println("\nCASO 2: Error en @Inmutable");

        Usuario original = new Usuario(10, "Carlos", Arrays.asList("USER"), 30, "carlos@email.com");
        Usuario modificado = new Usuario(99, "Carlos", Arrays.asList("USER"), 30, "carlos@email.com");

        try {
            InmutableValidator.validar(original, modificado);
            System.out.println("No debería pasar");
        } catch (CampoInmutableModificadoException e) {
            System.out.println(e.getMessage());
        }

        // =========================
        // CASO 3: @TextoLimpio
        // =========================
        System.out.println("\nCASO 3: Error en @TextoLimpio");

        Usuario caso3 = new Usuario(
                2,
                "Juan123", // inválido
                Arrays.asList("ADMIN"),
                30,
                "correo@email.com"
        );

        validarBean(validator, caso3);

        // =========================
        // CASO 4: @ListaValida
        // =========================
        System.out.println("\nCASO 4: Error en @ListaValida");

        Usuario caso4 = new Usuario(
                3,
                "Pedro",
                Arrays.asList("ADMIN", "ADMIN"), // duplicados
                30,
                "correo@email.com"
        );

        validarBean(validator, caso4);

        // =========================
        // CASO 5: @RangoNumerico
        // =========================
        System.out.println("\nCASO 5: Error en @RangoNumerico");

        Usuario caso5 = new Usuario(
                4,
                "Luis",
                Arrays.asList("USER"),
                10, // fuera de rango
                "correo@email.com"
        );

        validarBean(validator, caso5);

        // =========================
        // CASO 6: @EmailSimple
        // =========================
        System.out.println("\nCASO 6: Error en @EmailSimple");

        Usuario caso6 = new Usuario(
                5,
                "Ana",
                Arrays.asList("USER"),
                25,
                "correo_invalido" // inválido
        );

        validarBean(validator, caso6);

        // =========================
        // CASO 7: @NoVacio
        // =========================
        System.out.println("\nCASO 7: Error en @NoVacio");

        Usuario caso7 = new Usuario(
                6,
                "", // vacío
                new ArrayList<>(), // vacío
                25,
                null // null
        );

        validarBean(validator, caso7);
    }

    // Método auxiliar
    private static void validarBean(Validator validator, Usuario usuario) {

        Set<ConstraintViolation<Usuario>> errores = validator.validate(usuario);

        if (errores.isEmpty()) {
            System.out.println("Datos válidos");
        } else {
            for (ConstraintViolation<Usuario> error : errores) {
                System.out.println("- " + error.getPropertyPath() + ": " + error.getMessage());
            }
        }
    }
}