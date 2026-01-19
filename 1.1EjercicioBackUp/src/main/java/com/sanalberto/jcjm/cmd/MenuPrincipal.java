package com.sanalberto.jcjm.cmd;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

import static com.sanalberto.jcjm.lib.UserMethods.pedirRuta;
import static java.lang.IO.println;

public class MenuPrincipal {
    private Scanner scanner = new Scanner(System.in);
    private final Path dirOrigen = Path.of("src/main/resources/origen");
    private final Path dirBUCompleto = Path.of("src/main/resources/backUp");

    private boolean salir = false;



    public void muestraMenu(){
        String opcion;
        do {
            println("Elige una opcion:");
            println("1. Crea un nuevo BackUp");
            println("2. Crea un nuevo BackUp Incremental");
            println("0. Salir");
            opcion = this.pideOpcion();
            this.procesaOpcion(opcion);
        } while (!salir);
    }

    private String pideOpcion() {
        return this.scanner.nextLine();
    }

    private void procesaOpcion(String opcion) {
        switch (opcion){
            case "0" -> salir = true;
            case "1" -> {
                Path p = pedirRuta("Introduce la ruta del archivo: ");
                if (Files.exists(p)){
                    if (Files.isDirectory(p)){
                        mostrarEnPantalla("La ruta pertenece a un directorio");
                    }else mostrarEnPantalla("La ruta es de un archivo");
                }else mostrarEnPantalla("El archivo no existe");
            }
            case "2" -> {
                try {
                    List<Path> respuestas = infoArchivoService.
                            listarDirectorios(pedirRuta("Introduce la ruta del directorio")).toList();
                    for (Path respuesta : respuestas) {
                        mostrarEnPantalla(respuesta.toString());
                    }


                }catch (IOException e){
                    mostrarEnPantalla("Error al abrir directorio. " + e.getMessage());
                }
            }
            default -> {
                println("Opción no válida");
            }
        }
    }
}