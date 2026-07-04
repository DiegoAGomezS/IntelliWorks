package org.example;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.example.Exceptions.MaterialNoEncontradoException;
import org.example.Exceptions.PrestamoInvalidoException;
import org.example.Exceptions.ValidacionException;

import org.example.Models.Libro;
import org.example.Models.Material;
import org.example.Models.Revista;
import org.example.Models.Tesis;

import org.example.Repository.MaterialRepository;

import org.example.Services.BibliotecaService;
import org.example.Services.BusquedaService;
import org.example.Services.PrestamoService;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MaterialRepository materialRepository = new MaterialRepository();
    private static final ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
    private static final Validator validator = factory.getValidator();
    private static final BibliotecaService bibliotecaService = new BibliotecaService(materialRepository, validator);
    private static final BusquedaService busquedaService = new BusquedaService(materialRepository);
    private static final PrestamoService prestamoService = new PrestamoService();

    public static void main(String[] args) {
        int opcion;

        do {

            mostrarMenu();

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1 -> registrarMaterial();

                case 2 -> mostrarMateriales();

                case 3 -> buscarPorCodigo();

                case 4 -> buscarPorTitulo();

                case 5 -> realizarPrestamo();

                case 6 -> devolverMaterial();

                case 7 -> System.out.println("Saliendo del sistema...");

                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Sistema de Biblioteca ---");
        System.out.println("1. Registrar Material");
        System.out.println("2. Mostrar Materiales");
        System.out.println("3. Buscar por Código");
        System.out.println("4. Buscar por Título");
        System.out.println("5. Realizar Préstamo");
        System.out.println("6. Devolver Material");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void registrarMaterial() {
        System.out.print("Ingrese el tipo de material (Libro/Revista/Tesis): ");
        String tipo = scanner.nextLine();

        System.out.print("Ingrese el código: ");
        int codigo = Integer.parseInt(scanner.nextLine());

        System.out.print("Ingrese el título: ");
        String titulo = scanner.nextLine();

        System.out.print("Ingrese el año de publicacion: ");
        int anioPublicacion = scanner.nextInt();

        Material material;

        switch (tipo.toLowerCase()) {

            case "libro" -> material = new Libro(codigo, titulo, anioPublicacion);

            case "revista" -> material = new Revista(codigo, titulo, anioPublicacion);

            case "tesis" -> material = new Tesis(codigo, titulo, anioPublicacion);

            default -> {
                System.out.println("Tipo de material inválido");
                return;
            }
        }

        try {
            bibliotecaService.registrarMaterial(material);
            System.out.println("Material registrado exitosamente");
        } catch (ValidacionException e) {
            System.out.println("Error de validación: " + e.getMessage());
        }
    }

    private static void mostrarMateriales() {
        List<Material> materiales = busquedaService.listarMateriales();

        if (materiales.isEmpty()) {
            System.out.println("No hay materiales registrados");
            return;
        }

        System.out.println("\n--- Materiales Registrados ---");
        for (Material material : materiales) {
            System.out.println(material);
        }
    }

    private static void buscarPorCodigo() {
        System.out.print("Ingrese el codigo: ");
        int codigo = Integer.parseInt(scanner.nextLine());
    }

    private static void buscarPorTitulo() {
        System.out.print("Ingrese el titulo: ");
        String titulo = scanner.nextLine();
    }

    private static void realizarPrestamo() {
        System.out.print("Ingrese el codigo: ");
        int codigo = Integer.parseInt(scanner.nextLine());
    }

    private static void devolverMaterial() {
        System.out.print("Ingrese el codigo: ");
        int codigo = Integer.parseInt(scanner.nextLine());
    }

}

