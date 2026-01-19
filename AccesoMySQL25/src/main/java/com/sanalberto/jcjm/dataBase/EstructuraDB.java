package com.sanalberto.jcjm.dataBase;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import static java.lang.IO.println;

public class EstructuraDB {
    public static void createDB (String nameDB) {
        ConexionSGDB conexionSGDB  = new ConexionSGDB();
        Connection conSGBD = conexionSGDB.connect();
        try {
            Statement crearBD = conSGBD.createStatement(); // Procedimiento para lanzar secuencias SQL
            crearBD.executeUpdate("CREATE DATABASE IF NOT EXISTS " + nameDB);
        } catch (SQLException e) {
            println("La sentencia no está bien");
        }
    }
    public static void createTableCoches () {
        ConexionDB conexionDB = new ConexionDB();
        String tablaCochesString = "CREATE TABLE IF NOT EXISTS coches (\n" +
                "    id_coche INT AUTO_INCREMENT PRIMARY KEY,\n" +
                "    marca VARCHAR(50) NOT NULL,\n" +
                "    modelo VARCHAR(50) NOT NULL,\n" +
                "    año YEAR NOT NULL,\n" +
                "    bastidor VARCHAR(17) UNIQUE NOT NULL,\n" +
                "    precio DECIMAL(10, 2) NOT NULL,\n" +
                "    disponible BOOLEAN NOT NULL DEFAULT TRUE\n" +
                ");";
        try(Connection conDB = conexionDB.connect()){
            Statement crearTabla = conDB.createStatement();
            crearTabla.executeUpdate(tablaCochesString);
        }catch(SQLException e){
            println("Sentencia SQL incorrecta");
        }
    }
    public static void crearTablaClientes(){
        ConexionDB conexionDB = new ConexionDB();
        String tablaClientesString =
                    """
                        CREATE TABLE IF NOT EXISTS clientes (
                            id_cliente INT AUTO_INCREMENT PRIMARY KEY,
                            nombre VARCHAR(100) NOT NULL,
                            telefono VARCHAR(20),
                            email VARCHAR(100) UNIQUE
                        );
                    """;
        try(Connection conDB = conexionDB.connect()){
            Statement crearTabla = conDB.createStatement();
            crearTabla.executeUpdate(tablaClientesString);
        }catch(SQLException e){
            println("Sentencia SQL incorrecta");
        }
    }
    public static void crearTablaVentas(){
        ConexionDB conexionDB = new ConexionDB();

        String tablaVentasString =
                """
                    CREATE TABLE ventas (
                        id_venta INT AUTO_INCREMENT PRIMARY KEY,
                        id_coche INT UNIQUE NOT NULL,
                        id_cliente INT NOT NULL,
                        fecha_venta DATE NOT NULL,
                        precio_final DECIMAL(10, 2) NOT NULL,
                    
                        -- Definición de Claves Foráneas
                        FOREIGN KEY (id_coche) REFERENCES coches(id_coche),
                        FOREIGN KEY (id_cliente) REFERENCES clientes(id_cliente)
                    );
                    """;

        try(Connection conDB = conexionDB.connect()){
            Statement crearTabla = conDB.createStatement();
            crearTabla.executeUpdate(tablaVentasString);
        }catch(SQLException e){
            println("Sentencia SQL incorrecta");
        }
    }
}
