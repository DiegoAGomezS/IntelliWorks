package org.example;


import org.example.Model.Administrador;
import org.example.Model.Caja;
import org.example.Model.Usuario;
import org.example.Service.Repository;
import org.example.Service.ServicioUsuario;
import org.example.Service.ServicioAdministrador;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ServicioUsuario servicioUsuario = new ServicioUsuario();

        servicioUsuario.guardar(new Usuario("Diego", "Gomez"));

        servicioUsuario.buscarTodos().forEach(System.out::println);

        ServicioAdministrador servicioAdministrador = new ServicioAdministrador();

        servicioAdministrador.guardar(new Administrador("Fernando", "Zapata", "fz@uamv.edu.ni"));

        servicioAdministrador.buscarTodos().forEach(System.out::println);
    }
}