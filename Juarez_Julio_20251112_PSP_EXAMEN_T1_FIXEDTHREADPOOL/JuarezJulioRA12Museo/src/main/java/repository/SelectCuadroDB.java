package repository;

import dataBase.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SelectCuadroDB {
    public static String cuadroByIdAutor(int autor_id){
        String nombreCuadro = "";
        String selectTitulo = "SELECT titulo FROM cuadro WHERE autor_id = ?";
        PreparedStatement pst = null;
        ConexionBD conexionBD = new ConexionBD();
        try (Connection con =conexionBD.connect()){
            pst = con.prepareStatement(selectTitulo);

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                if (rs.getInt("autor_id") == autor_id) {
                    nombreCuadro = rs.getString("titulo");
                }

            }
        } catch (SQLException e) {

        }
        return nombreCuadro;
    }
}

