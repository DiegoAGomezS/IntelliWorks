package org.example;

import org.example.Models.Estudiante;
import org.example.Models.Estudiante;
import org.example.Services.*;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        while (true) {
            System.out.println("Seleccione una opción:");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Mostrar información del estudiante");
            System.out.println("3. Mostrar Estudiantes Aprobados");
            System.out.println("4. Mostrar Estudiantes Reprobados");
            System.out.println("6. Salir");
            Scanner sc = new Scanner(System.in);
            int opcion = sc.nextInt();
            switch (opcion) {
            case 1:
                mainInsertarEstudiante();
                break;
            case 2:
            }


        }
    }

    public static void mainInsertarEstudiante() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el codigo del estudiante:");
        String codigo = sc.next();
        System.out.println("Ingrese el nombre del estudiante:");
        String nombre = sc.next();
        System.out.println("Ingrese el promedio del estudiante:");
        Float promedio = sc.nextFloat();
        System.out.println("Ingrese la carrera del estudiante:");
        String carrera = sc.next();
        System.out.println("Ingrese la duracion del estudiante:");
        int duracion = sc.nextInt();
        


    }

}