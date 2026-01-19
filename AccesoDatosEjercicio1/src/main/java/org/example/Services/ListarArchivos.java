package org.example.Services;


import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static org.example.Lib.UserMethods.pedirRuta;

public class ListarArchivos {
    private void procesarOpcion(String opcion){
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
                    ArrayList<String> respuesta = infoArchivoServices.listarDirectorios(pedirRuta("Introduce la ruta del directorio"));
                }
            }
        }
    }

}
