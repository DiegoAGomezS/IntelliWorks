package org.example.Models;

import org.example.Annotations.*;

import java.util.List;

public class Usuario {

    @Inmutable
    private int id;

    @NoVacio
    @TextoLimpio
    private String nombre;

    @NoVacio
    @ListaValida
    private List<String> roles;

    @RangoNumerico(min = 18, max = 60)
    private Integer edad;

    @NoVacio
    @EmailSimple
    private String email;



    public Usuario() {
    }

    public Usuario(int id, String nombre, List<String> roles, Integer edad, String email) {
        this.id = id;
        this.nombre = nombre;
        this.roles = roles;
        this.edad = edad;
        this.email = email;
    }


    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public List<String> getRoles() { return roles; }
    public Integer getEdad() { return edad; }
    public String getEmail() { return email; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setRoles(List<String> roles) { this.roles = roles; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", roles=" + roles +
                ", edad=" + edad + ", email='" + email + '\'' +
                '}';
    }
}
