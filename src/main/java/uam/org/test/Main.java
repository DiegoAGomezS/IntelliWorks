package uam.org.test;

import uam.org.Service.ServiceEstudiante;
import uam.org.model.Estudiante;

public class Main {

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante();
        ServiceEstudiante.insertarEstudiante(estudiante);
        Estudiante estudiante1 = new Estudiante();
        ServiceEstudiante.insertarEstudiante(estudiante1);
        ServiceEstudiante.insertarEstudiante();
    }

}
