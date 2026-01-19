package dataBase;


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class EstructuraDB {

    public static void createTableCoches(){
        ConexionBD connectionBD = new ConexionBD();
        String tablaCochesString = "CREATE TABLE IF NOT EXISTS coches (\n" +
                "id_coche NUMBER GENERATED ALWAYS AS IDENTITY START WITH 1 PRIMARY KEY,\n" +
                "MARCA VARCHAR2(50) NOT NULL,\n" +
                "MODELO VARCHAR2(50) NOT NULL,\n" +
                "ANIO NUMBER(4) NOT NULL, -- Usamos NUMBER(4) para el año\n" +
                "BASTIDOR VARCHAR2(17) CONSTRAINT UQ_COCHE_BASTIDOR UNIQUE NOT NULL,\n" +
                "PRECIO NUMBER(10, 2) NOT NULL,\n" +
                "DISPONIBLE NUMBER(1) CONSTRAINT CHK_DISPONIBLE CHECK (DISPONIBLE IN (1,0)) -- Restricción de valor\n" +
                ")";
        try(Connection conBD = connectionBD.connect()){
            Statement crearTabla = conBD.createStatement();
            crearTabla.executeUpdate(tablaCochesString);
        }catch(SQLException e){
            System.out.println("Sentencia SQL incorrecta");
        }
    }

    public static void createTablaClientes(){
        ConexionBD connectionBD = new ConexionBD();
        String tablaClientesString ="CREATE TABLE CLIENTES (\n" +
                "                          ID_CLIENTE NUMBER GENERATED ALWAYS AS IDENTITY START WITH 101 PRIMARY KEY,\n" +
                "                          NOMBRE VARCHAR2(100) NOT NULL,\n" +
                "                          TELEFONO VARCHAR2(20),\n" +
                "                          EMAIL VARCHAR2(100) CONSTRAINT UQ_CLIENTE_EMAIL UNIQUE\n" +
                ");";
        try(Connection conBD = connectionBD.connect()){
            Statement crearTabla = conBD.createStatement();
            crearTabla.executeUpdate(tablaClientesString);
        }catch(SQLException e){
            System.out.println("Sentencia SQL incorrecta en Ventas");
        }
    }

    public static void createTableVentas(){
        ConexionBD connectionBD = new ConexionBD();
        String tablaVentasString ="CREATE TABLE IF NOT EXISTS VENTAS (\n" +
                "ID_VENTA NUMBER GENERATED ALWAYS AS IDENTITY START WITH 1 PRIMARY KEY,\n" +
                "ID_COCHE NUMBER CONSTRAINT UQ_VENTA_COCHE UNIQUE NOT NULL, -- UNIQUE para asegurar que un coche se vende una sola vez\n" +
                "ID_CLIENTE NUMBER NOT NULL,\n" +
                "FECHA_VENTA DATE DEFAULT SYSDATE NOT NULL, -- DATE es el tipo estándar para fechas\n" +
                "PRECIO_FINAL NUMBER(10, 2) NOT NULL,\n" +
                "\n" +

                "                        CONSTRAINT FK_VENTA_COCHE FOREIGN KEY (ID_COCHE)\n" +
                "                            REFERENCES COCHES(ID_COCHE),\n" +
                "                        CONSTRAINT FK_VENTA_CLIENTE FOREIGN KEY (ID_CLIENTE)\n" +
                "                            REFERENCES CLIENTES(ID_CLIENTE)\n" +
                ")";
        try(Connection conBD = connectionBD.connect()){
            Statement crearTabla = conBD.createStatement();
            crearTabla.executeUpdate(tablaVentasString);
        }catch(SQLException e){
            System.out.println("Sentencia SQL incorrecta");
        }
    }
}