import dataBase.ConexionBD;
import dataBase.EstructuraDB;
import menus.MenuPrincipal;

public class MuseosApp {
    static void main() {

        //ConexionBD conexion = new ConexionBD();
        //conexion.connect();
        //EstructuraDB estructuraDB = new EstructuraDB();
        //estructuraDB.cargarScript();

        MenuPrincipal menuPrincipal = new MenuPrincipal();
        menuPrincipal.muestraMenu();

    }
}
