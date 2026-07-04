package org.example.Models;

import org.example.anotaciones.CadenaVacia;
import org.example.anotaciones.NumeroMinimo;

public class Estudiante extends Identity {
    @CadenaVacia(min = 0, message = "El nombre no puede estar vacia")
    private String nombre;
    @CadenaVacia(min = 0, message = "El apellido no puede estar vacio")
    private String apellido;
    @NumeroMinimo(minimo = 18, message = "Solo mayores a 18 años")
    private Integer edad;
    @CadenaVacia(min = 0, message = "La direccion no puede estar vacia")
    private String direccion;
    private Integer telefono;
    private String email;

    public Estudiante(String nombre, String apellido,
                      Integer edad, String direccion,
                      Integer telefono, String email) {
        super();
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
    }

    public Estudiante() {
        super();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", edad=" + edad +
                ", direccion='" + direccion + '\'' +
                ", telefono=" + telefono +
                ", email='" + email + '\'' +
                '}';
    }
}

