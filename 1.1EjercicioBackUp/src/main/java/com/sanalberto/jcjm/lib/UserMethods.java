package com.sanalberto.jcjm.lib;

import java.nio.file.Path;
import java.util.Scanner;

import static java.lang.IO.println;

public class UserMethods {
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
}
