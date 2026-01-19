package com.sanalberto.jcjm.menus;

import java.nio.file.Path;
import java.util.Scanner;

import static java.lang.IO.print;
import static java.lang.IO.println;

public class MenuPrincipal {
    Scanner sc = new Scanner(System.in);
    public void muestraMenu() {
        int opcion = 0;
        while (opcion != 4) {
            println("1. Leer libros.xml con JAXB.");
            println("2. Escribir catalogo.xml con JAXB.");
            println("3. Leer concesionario.xml con JAXB.");
            println("4. Salir");
            print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    Path p = pedirRutaJson("Introduce la ruta del archivo Json");
                case 2:
                    escribirLibrosService.escribirLibros();
                case 3:
                    leerConcesionarioService.leerConcesionario();
                case 4:
                    println("¡Hasta Pronto!");
                    System.exit(0);
                default:
                    println("Opción no válida.");
            }
        }

    }
}
