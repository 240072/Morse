package com.sanalberto.jcjm;

import com.sanalberto.jcjm.dataBase.ConexionSGDB;
import com.sanalberto.jcjm.dataBase.EstructuraDB;

public class MySQLApp {
    static void main() {
        EstructuraDB estructuraDB = new EstructuraDB();
        //estructuraDB.createDB("PruebaDB");
        estructuraDB.createTableCoches();
        estructuraDB.crearTablaClientes();
        estructuraDB.crearTablaVentas();
    }
}
