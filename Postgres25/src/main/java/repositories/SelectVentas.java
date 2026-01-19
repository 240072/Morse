package repositories;

import dataBase.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SelectVentas {
    public int obtenerIdCochePorVenta(int idVenta) {
        String sql = "SELECT id_coche FROM venta WHERE id_venta = ?";
        ConexionBD conexionBD = new ConexionBD();
        int idCoche = 0;

        try (Connection con = conexionBD.connect();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, idVenta);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                idCoche = rs.getInt("id_coche");
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar venta: " + e.getMessage());
        }

        return idCoche;
    }
}