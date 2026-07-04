package org.example;


import java.sql.*;

import org.example.Models.Estudiante;
import org.example.Servicio.EstudianteDao;
import org.example.Servicio.IEstudianteDao;
import org.example.Servicio.ServicioDataBase;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        IEstudianteDao dao = new EstudianteDao (ServicioDataBase.
                getInstance().createConnection());
        Estudiante e = new Estudiante();
        e.setNombre("Juanito");
        e.setCif("12345678A");
        dao.insert(e);
    }
}