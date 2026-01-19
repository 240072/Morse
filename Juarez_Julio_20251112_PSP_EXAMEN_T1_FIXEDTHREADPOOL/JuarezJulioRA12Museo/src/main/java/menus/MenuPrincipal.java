package menus;

import libs.Leer;
import services.MostrarObrasServices;
import services.MuseoServices;

import java.util.Scanner;

import static java.lang.IO.println;

public class MenuPrincipal {
    private boolean salir = false;
    private Scanner sc = new Scanner(System.in);

    public void mostrar(String mensaje){
        println(mensaje);
    }

    public void muestraMenu() {
        String opcion;
        do {
            mostrar("Elige una opcion:");
            mostrar("1. Insertar los cuadros nuevos del archivo cuadros.xml");
            //el listado de las obras deberá aparecer por pantalla y generarse en un json.
            mostrar("2. Obras de un autor y el museo donde se exponen.");
            mostrar("3. Cambiar el museo donde se expone una obra.");
            mostrar("0. Salir");
            opcion = this.pideOpcion();
            this.procesaOpcion(opcion);
        } while (!salir);
    }

    private String pideOpcion() {
        return this.sc.nextLine();
    }

    private void procesaOpcion(String opcion) {
        switch (opcion) {
            case "0" -> salir = true;
            case "1" -> {
                MuseoServices museoServices = new MuseoServices();
                museoServices.insetarCuadrosServices ();

            }
            case "2" -> {
                MostrarObrasServices museoServices = new MostrarObrasServices();
                Scanner sc = new Scanner(System.in);
                System.out.println("Introduce nombre de Autor: ");
                sc.nextLine();
                museoServices.buscarTitulo(museoServices.buscaridActor(String.valueOf(sc)));
                System.out.println("Las obras de ese autor son: " );

            }
            default -> System.out.println("Opción incorrecta");
        }
    }
}