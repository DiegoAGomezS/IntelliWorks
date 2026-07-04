package org.example;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import org.example.Models.Estudiante;

public class Main {
    // Lista para persistencia temporal en memoria
    private static List<Estudiante> estudiantes = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) { // Uso de bandera lógica como buena práctica
            System.out.println("\n--- MENÚ DE GESTIÓN ACADÉMICA ---");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Mostrar todos los estudiantes");
            System.out.println("3. Mostrar Estudiantes Aprobados (>= 60)");
            System.out.println("4. Mostrar Estudiantes Reprobados (< 60)");
            System.out.println("5. Salir");

            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    mainInsertarEstudiante();
                    break;
                case 2:
                    mostrarEstudiantes(estudiantes);
                    break;
                case 3:
                    // Filtrado lógico: se podría mover a un Service
                    mostrarEstudiantes(estudiantes.stream().filter(e -> e.getPromedio() >= 60).toList());
                    break;
                case 4:
                    mostrarEstudiantes(estudiantes.stream().filter(e -> e.getPromedio() < 60).toList());
                    break;
                case 5:
                    salir = true; // Actualización de la condición de parada [cite: 24, 46]
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    public static void mainInsertarEstudiante() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese código:"); String codigo = sc.next();
        System.out.println("Ingrese nombre:"); String nombre = sc.next();
        System.out.println("Ingrese promedio:"); float promedio = sc.nextFloat();
        System.out.println("Ingrese la carrera del estudiante:"); String carrera = sc.next();

        // Se crea el objeto y se añade a la lista
        estudiantes.add(new Estudiante(codigo, nombre, promedio, carrera));
        System.out.println("Estudiante registrado con éxito.");
    }

    public static void mostrarEstudiantes(List<Estudiante> lista) {
        if (lista.isEmpty()) System.out.println("No hay registros.");
        for (Estudiante e : lista) System.out.println(e);
    }
}