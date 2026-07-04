package org.example.Repository;

import org.example.Exceptions.MaterialNoEncontradoException;
import org.example.Models.Material;

import java.util.ArrayList;
import java.util.List;

public class MaterialRepository {

    private final List<Material> materiales;

    public MaterialRepository() {
        this.materiales = new ArrayList<>();
    }

    public void guardar(Material material) {
        materiales.add(material);
    }

    public List<Material> listarTodos() {
        return materiales;
    }

    public Material buscarMaterial(int codigo) {

        for (Material material : materiales) {

            if (material.getCodigo() == codigo) {
                return material;
            }
        }

        throw new MaterialNoEncontradoException(
                "No se encontró un material con el código: " + codigo
        );
    }

    public List<Material> buscarMaterial(String titulo) {

        List<Material> resultados = new ArrayList<>();

        for (Material material : materiales) {

            if (material.getTitulo().toLowerCase()
                    .contains(titulo.toLowerCase())) {

                resultados.add(material);
            }
        }

        if (resultados.isEmpty()) {

            throw new MaterialNoEncontradoException(
                    "No se encontraron materiales con el título: " + titulo
            );
        }

        return resultados;
    }

    public boolean eliminar(int codigo) {

        Material material = buscarMaterial(codigo);

        return materiales.remove(material);
    }
}