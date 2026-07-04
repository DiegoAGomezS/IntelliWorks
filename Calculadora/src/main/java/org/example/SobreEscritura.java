package org.example;

public class SobreEscritura {
}

class Estudiante{
    protected String nombre;
    protected int edad;

    public Estudiante(String nombre, int edad){
        this.nombre = nombre;
    }

    public void ValidarNombre() {
        if (this.nombre.equals("")){
            System.out.println("El nombre del estudiante es obligatorio");
        }
    }
}

class EstudianteTrabajador extends Estudiante{
    public EstudianteTrabajador(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void ValidarNombre() {
        if (this.nombre.isEmpty() || this.nombre.isBlank()){
            System.out.println("El nombre del estudiante es obligatorio");
        }
    }
}