package org.example.Service;

import org.example.Database.dataBase;
import org.example.Model.Usuario;

import java.util.List;

public class ServicioUsuario implements Repository<Usuario> {

    private final List<Usuario> usuarios;

    public ServicioUsuario() {
        this.usuarios = dataBase
                .getInstance()
                .getTable("usuarios");
    }

    @Override
    public void guardar(Usuario entidad) {
        usuarios.add(entidad);
    }


    @Override
    public Usuario buscarPorId(String id) {
        return usuarios.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Usuario> buscarTodos() {
        return usuarios;
    }
}
