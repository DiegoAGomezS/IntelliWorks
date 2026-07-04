package org.example.Service;

import org.example.Model.Administrador;
import org.example.Database.dataBase;

import java.util.List;

public class ServicioAdministrador implements Repository<Administrador> {

    private final List<Administrador> administradores;

    public ServicioAdministrador() {
        this.administradores = dataBase.getInstance().getTable("Administradores");
    }

    @Override
    public void guardar(Administrador entidad) {

    }

    @Override
    public Administrador buscarPorId(String id) {
        return administradores.stream().filter(admin -> admin.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Administrador> buscarTodos() {
        return List.of();
    }
}
