package repositories;

import dataBase.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ActualizarEstadoCocheDB {
    public static boolean cancelarDisponibilidadCoche(Integer idCoche) throws SQLException { // hacemos el trhow para que lance la excepción a quien la quiera
        Boolean cancelacionOk = false; // la inicializamos falsa para que luego nos confirme si ha realizado el update
        String actualizarEstado = "UPDATE coches SET disponible=false WHERE idCoche=? "; // probamos que haga el update a false aunque podemos tener problemas porque es un tinyint
        PreparedStatement pst = null;
        ConexionBD conexionBD = new ConexionBD();
        Connection con =conexionBD.connect();
        pst.setInt(1, idCoche); // hace referencia al int que en este caso es idCoche y lo que hará será buscar en la base de datos
        pst.executeUpdate(); // para que pueda actualizar
        cancelacionOk = true;

        return cancelacionOk;
    }
}
