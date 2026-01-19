package com.sanalberto.jcjm.services;

import com.sanalberto.jcjm.dataBase.ConexionDB;
import com.sanalberto.jcjm.models.Coche;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class InsertarDatosBase {
    public static void insertCoche(Coche coche)
    {
        String insertCocheString = "INSERT INTO coches VALUES(?,?,?,?,?,?,?,?,?)";
        PreparedStatement insertCoche = null;
        ConexionDB conexionDB = new ConexionDB();
        try(Connection con = conexionDB.connect()){
        }
    }
}
