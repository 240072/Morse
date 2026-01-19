package repository;

import DAOs.Cuadro;
import dataBase.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarCuadroDB {
    public static boolean insertarCuadro(Cuadro cuadro){
        Boolean respuesta;
        String insertarCuadroString = "INSERT INTO cuadros VALUES(?,?,?,?,?)";
        PreparedStatement pst = null;
        ConexionBD conexionBD = new ConexionBD();
        try (Connection con = conexionBD.connect()){
            pst = con.prepareStatement(insertarCuadroString);
            pst.setString(1,cuadro.getTitulo());
            pst.setInt(2,cuadro.getAnio_creacion());
            pst.setString(3,cuadro.getTecnica());
            pst.setInt(4,cuadro.getAutor_id());
            pst.setInt(4,cuadro.getMuseo_id());
            respuesta = true;
        } catch (SQLException e) {
            respuesta = false;
        }
        return respuesta;
    }
}
