package org.example.Lib;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.stream.Stream;

import static java.lang.IO.println;

public class UserMethods {
    public static Integer pedirEntero(String mensaje){
        boolean enteroOk = false;
        Integer entero = 0;
        Scanner sc = new Scanner(System.in);
        println(mensaje);
        while (enteroOk == false) {
            entero = sc.nextInt();
            enteroOk = true;
        }
        return entero;
    }
    public static Path pedirRuta(String mensaje){
        boolean pathOk = false;
        Path p = Path.of("");
        Scanner sc = new Scanner(System.in);
        println(mensaje);
        while (!pathOk) {
            try {
                p = Path.of(sc.nextLine());
                pathOk = true;
            } catch (Exception e) {
                println("Vuelve a introducir el dato");
                sc = null;
                sc = new Scanner(System.in);
            }
        }
        return p;
    }
    public static void listarDirectorios (Path path) throws IOException {
        Stream<Path> lista = Files.list(path);
    }
}
