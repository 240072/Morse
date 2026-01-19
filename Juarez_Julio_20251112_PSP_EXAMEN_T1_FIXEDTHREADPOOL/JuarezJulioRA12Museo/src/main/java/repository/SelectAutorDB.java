package repository;

import dataBase.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SelectAutorDB {
    public static Integer idByAutor(String nombre){
        Integer idAutor = 0;
        String selectAutor = "SELECT autor_id FROM autor WHERE nombre_autor = ?";
        PreparedStatement pst = null;
        ConexionBD conexionBD = new ConexionBD();
        try (Connection con =conexionBD.connect()){
            pst = con.prepareStatement(selectAutor);

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                if (rs.getString("nombre_autor").contains(nombre)) {
                    idAutor = rs.getInt("autor_id");
                }

            }
        } catch (SQLException e) {
            idAutor = 0;

        }
        return idAutor;
    }
}
