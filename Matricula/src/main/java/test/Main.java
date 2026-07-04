package test;

import model.Estudiante;
import service.IService;
import service.Service;

import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        IService service = new Service();
        Estudiante estudiante = service.findById(UUID.fromString("4f7e2894-20a4-43d9-a191-350cc08acad5")
                , Estudiante.class);
        service.insert(estudiante);
        List<Estudiante> estudiantes = service.findAll("Estudiante.findAll", Estudiante.class);
        estudiantes.forEach(System.out::println);
    }
}
