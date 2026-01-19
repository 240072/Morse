package repositories;


import DAOs.Cliente;
import dataBase.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertarClientesDB {
    public static boolean insertCliente(Cliente cliente) {
        Boolean respuesta;
        String insertClienteString = "INSERT INTO clientes (NOMBRE, TELEFONO, EMAIL)VALUES (?,?,?)";
        PreparedStatement pst = null;
        ConexionBD conexionBD = new ConexionBD();
        try (Connection con =conexionBD.connect()){
            pst = con.prepareStatement(insertClienteString);
            pst.setString(1,cliente.getNombre());
            pst.setString(2,cliente.getTelefono());
            pst.setString(3,cliente.getEmail());
            pst.executeUpdate();
            respuesta = true;
        } catch (SQLException e) {
            respuesta = false;
        }
        return respuesta;
    }
}