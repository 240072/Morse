package dataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    //definimos como constantes los datos de la conexión a la base de datos
    private static final String URL = "jdbc:oracle:thin:@//localhost:1522/Concesionario";
    private static final String USUARIO = "userConcesionario";
    private static final String PASSWORD = "password";

    public static Connection connect(){
        Connection conexion = null;
        try {
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión OK");
        } catch (SQLException e) {
            System.out.println("Conexión mal");
        }
        return conexion;
    }
}