package org.example.Servicio;

import org.example.Models.Estudiante;

import java.sql.SQLException;
import java.util.List;

public interface IEstudianteDao {
    void insert(Estudiante e) throws SQLException;
    void update(Estudiante e);
    List<Estudiante> selectAll();
}
