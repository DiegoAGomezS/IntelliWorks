package org.example.Util;

import org.example.Models.Estudiante;

import java.util.ArrayList;
import java.util.List;

public class Global {
    private static Global instancia;
    private List<Estudiante> tablaEstudiante = new ArrayList<Estudiante>();

    public static Global getInstancia() {
        if (instancia == null) {
            instancia = new Global();
        }
        return instancia;
    }

    public List<Estudiante> getTablaEstudiante() {
        return tablaEstudiante;
    }

    private Global () {}

}
