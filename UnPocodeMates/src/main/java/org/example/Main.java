package org.example;
/***
 * Author: Julio Juárez
 * Description: Programa para calcular múltiplos y divisores
 * Date: 1/10/25
 */

import java.util.Scanner;

import static java.lang.IO.println;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
// Declaración de variables
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        while (opcion !=3){
            println("1.- Múltiplos de un número");
            println("2.- Divisores de un número");
            println("3.- Salir");
            println("Introduce opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
            switch (opcion){
                case 1 -> buscarMultiplos(scanner);
                case 2 -> buscarDivisores(scanner);
                case 3 -> println("Fin de programa");
                default -> println("Opción no contemplada");
            }
        }
    }
    private static void buscarMultiplos(Scanner scanner) {
        println("Introduce un número");
        int numero = scanner.nextInt();
        println("Los primeros 100 múltiplos de " + numero + " son:");
        for (int contador = 1; contador <= 100; contador++){
            println(numero * contador);
        }
    }
    private static void buscarDivisores(Scanner scanner) {
        println("Introduce un número");
        int numero = scanner.nextInt();
        println("Los divisores de " + numero + " son:");
        for (int contador = 1; contador <= numero; contador++){
            if (numero % contador == 0){
                println(contador);
            }
        }
    }


}
