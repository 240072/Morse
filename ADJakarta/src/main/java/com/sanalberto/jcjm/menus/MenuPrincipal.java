package com.sanalberto.jcjm.menus;

import com.sanalberto.jcjm.services.EscribirLibrosService;
import com.sanalberto.jcjm.services.LeerConcesionarioService;
import com.sanalberto.jcjm.services.LeerLibrosService;

import java.util.Scanner;

import static java.lang.IO.print;
import static java.lang.IO.println;

public class MenuPrincipal {
    Scanner sc = new Scanner(System.in);
    LeerLibrosService leerLibrosService = new LeerLibrosService();
    EscribirLibrosService escribirLibrosService = new EscribirLibrosService();
    LeerConcesionarioService leerConcesionarioService = new LeerConcesionarioService();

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
                println(leerLibrosService.leerLibros());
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

