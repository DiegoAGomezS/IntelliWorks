package org.example;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.example.Exception.RegistroException;
import org.example.Models.Estudiante;
import org.example.Services.IServiceEstudiante;
import org.example.Services.ServiceEstudiante;
import org.example.Services.ServiceValidationEstudiantes;
import org.example.Validators.Procesador;


import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws RegistroException {
        Estudiante estudiante = new Estudiante("Norman",
                "Cash", 16,
                "SuCasa",
                22323232,
                "norman@gmail.com");
        Procesador.validar(estudiante);
        Validator validator = Validation
                .buildDefaultValidatorFactory().getValidator();
        Set<ConstraintViolation<Estudiante>> violations = validator
                .validate(estudiante);
        for  (ConstraintViolation<Estudiante> violation : violations) {
            System.out.println(violation.getMessage());
        }

        ServiceValidationEstudiantes.validacionEstudiante(estudiante);
        IServiceEstudiante s = new ServiceEstudiante();
        s.addEstudiante(estudiante);

        String password = "H0la";
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        boolean hasUpper = password.chars().allMatch(Character::isUpperCase);
    }
}