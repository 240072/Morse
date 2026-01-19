package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.IO.println;

public class ConexionBD {
    //definimos como constantes los datos de la conexión a la base de datos
    private static final String URL = "jdbc:postgres://localhost:5532/museo";
    private static final String USUARIO = "postgres";
    private static final String PASSWORD = "admin";

    public static Connection connect(){
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (SQLException e) {
            println("Conexión mal");
        }
        return conexion;
    }
}
