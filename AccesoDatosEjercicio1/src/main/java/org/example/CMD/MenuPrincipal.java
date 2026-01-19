package org.example.CMD;

import org.example.Lib.UserMethods;
import org.example.Services.OrdenarLista;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static java.lang.IO.println;
import static org.example.Lib.UserMethods.pedirRuta;

public class MenuPrincipal {
    public void pedirNumero(){

        UserMethods userMethods = new UserMethods();
        OrdenarLista ordenar = new OrdenarLista();
        public void pedirNumero(){
            println("Este programa ordena 3 números de mayor a menor");
            ArrayList<Integer> lista = new ArrayList<>();
            Integer index = 0;
            for (int i = 1; i <= 3; i++) {
                lista.add(index);
            }
        }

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
}
