package org.example.Services;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.example.Exceptions.ValidacionException;
import org.example.Models.Material;
import org.example.Repository.MaterialRepository;

import java.util.List;
import java.util.Set;

public class BibliotecaService {

    private final MaterialRepository repository;
    private final Validator validator;

    public BibliotecaService(MaterialRepository repository, Validator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public void registrarMaterial(Material material) {

        Set<ConstraintViolation<Material>> errores =
                validator.validate(material);

        if (!errores.isEmpty()) {

            StringBuilder mensaje = new StringBuilder();

            for (ConstraintViolation<Material> error : errores) {
                mensaje.append(error.getPropertyPath())
                        .append(": ")
                        .append(error.getMessage())
                        .append("\n");
            }

            throw new ValidacionException(mensaje.toString());
        }

        repository.guardar(material);
    }

    public List<Material> obtenerMateriales() {
        return repository.listarTodos();
    }
}