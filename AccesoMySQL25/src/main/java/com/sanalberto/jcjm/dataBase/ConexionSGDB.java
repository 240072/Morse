package com.sanalberto.jcjm.dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.IO.println;

public class ConexionSGDB {
    // Definimos la conexion a la base de datos, necesitamos saber donde está la base de datos
    private static final String URL = "jdbc:mysql://localhost:3307";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "root";

    public static Connection connect (){
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            println("Se ha conectado correctamente");
        } catch (SQLException e) {
            println("No se ha conectado correctamente");

        }
        return conexion;
    }
}
