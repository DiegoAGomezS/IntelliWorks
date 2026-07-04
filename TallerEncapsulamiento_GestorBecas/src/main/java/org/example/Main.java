package org.example;
import org.example.Models.*;
import org.example.Service.GestionBecas;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante(202401,
                "Diego Gómez",
                92.5,
                500.0);
        Beca becaExcelencia = new Beca("Excelencia Académica",
                90.0,
                50);
        GestionBecas gestor = new GestionBecas();

        System.out.println("--- Inicio de Proceso de Selección ---");
        gestor.procesarSolicitud(estudiante1, becaExcelencia);
        System.out.println("--- Proceso Finalizado ---");
    }
}