package uam.org.Service;

import uam.org.model.Estudiante;

public class ServicioEstudianteJava {

    private String calificacion;

    public static Double calcularBeca(InterfaceEstrategiaBeca estrategia,
                               Estudiante estudiante) {
        return estrategia.calcularBeca(estudiante);

    }
}
