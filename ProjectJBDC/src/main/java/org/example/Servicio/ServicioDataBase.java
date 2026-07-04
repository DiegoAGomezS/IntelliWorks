package org.example.Servicio;

import java.sql.Connection;
import java.sql.DriverManager;

public class ServicioDataBase {
    private static final ServicioDataBase instance = new ServicioDataBase();
    private final String URL = "jdbc:postgresql://localhost:5432/POO";
    private final String USER = "postgres";
    private final String PASSWORD = "1234";

    public static ServicioDataBase getInstance() {
        return instance;
    }

    public Connection createConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private ServicioDataBase() {}
}
