package uam.org.test;

import uam.org.Service.ClaseBecaA;
import uam.org.Service.ClaseBecaB;
import uam.org.Service.ServiceEstudiante;
import uam.org.Service.ServicioEstudianteJava;
import uam.org.model.Estudiante;

public class Main {

    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante("24013700",
                "Diego", "Gómez", "dagomez2978@uamv.edu.ni", 98.23);
        ServiceEstudiante.insertarEstudiante(estudiante);
        Estudiante estudiante1 = new Estudiante("34568900",
                "Juan", "Bodoque", "jcbodoque@uamv.edu.ni", 89.78);
        ServiceEstudiante.insertarEstudiante(estudiante1);
        ServiceEstudiante.insertarEstudiante(estudiante);
    }

    public static void calcularBeca(Estudiante estudiante) {
        if (estudiante.getPromedio() >= 90) {
            System.out.println("Su beca es: " + ServicioEstudianteJava.
                    calcularBeca(new ClaseBecaA(), estudiante));
        }
        if (estudiante.getPromedio() >= 80) {
            System.out.println("Su beca es:" + ServicioEstudianteJava.
                    calcularBeca(new ClaseBecaB(), estudiante));
        }
    }
}

