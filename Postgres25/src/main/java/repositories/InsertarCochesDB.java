package repositories;

import DAOs.Coche;
import dataBase.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarCochesDB {
    public static boolean insertCoche(Coche coche) {
        Boolean respuesta;
        String insertCocheString = "INSERT INTO coches (MARCA, MODELO, ANIO, BASTIDOR, PRECIO, DISPONIBLE) VALUES (?,?,?,?,?,?)";
        PreparedStatement pst = null;
        ConexionBD conexionBD = new ConexionBD();
        try (Connection con =conexionBD.connect()){
            pst = con.prepareStatement(insertCocheString);
            pst.setString(1,coche.getMarca());
            pst.setString(2,coche.getModelo());
            pst.setShort(3,coche.getAnio());
            pst.setString(4,coche.getBastidor());
            pst.setDouble(5,coche.getPrecio());
            pst.setInt(6,coche.isDisponible(coche.getIdCoche()));
            pst.executeUpdate();
            respuesta = true;
        } catch (SQLException e) {
            respuesta = false;
        }
        return respuesta;
    }
}