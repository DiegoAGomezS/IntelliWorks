package uam.org.Service;

import uam.org.config.Global;
import uam.org.model.Estudiante;

public class ServiceEstudianteDB implements IEstudianteServiceDB {


    @Override
    public Estudiante insertarEstudiante(Estudiante e) {
        Global.listaEstudiantes.add(e);
        return e;
    }

    @Override
    public void eliminarEstudiante(Estudiante e) {
        Global.listaEstudiantes.remove(e);

    }

    @Override
    public Estudiante obtenerEstudiante(Estudiante e) {
        Global.listaEstudiantes.stream()
                .filter(estudiante -> estudiante.equals(e)).findFirst().orElse(null);
        return null;
    }

    @Override
    public Estudiante actualizarEstudiante(Estudiante e) {
        return null;
    }
}
