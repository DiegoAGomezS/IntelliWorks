package org.example.Services;

import org.example.Models.Material;
import org.example.Repository.MaterialRepository;

import java.util.List;

public class BusquedaService {

    private final MaterialRepository repository;

    public BusquedaService(MaterialRepository repository) {
        this.repository = repository;
    }

    public Material buscarPorCodigo(int codigo) {
        return repository.buscarMaterial(codigo);
    }

    public List<Material> buscarPorTitulo(String titulo) {
        return repository.buscarMaterial(titulo);
    }

    public List<Material> listarMateriales() {
        return repository.listarTodos();
    }
}