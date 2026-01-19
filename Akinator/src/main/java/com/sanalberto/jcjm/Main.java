package com.sanalberto.jcjm;
/***
 * Author: Julio Juárez
 * Description: Juego Akinator mediante If anidados
 * Date: 25/09/25
 */

import java.util.Scanner;

import static java.lang.IO.println;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        println("🎮 ¡Bienvenido al Akinator de personajes de videojuegos!");
        println("Piensa en un personaje famoso de videojuegos y yo intentaré adivinarlo.\uD83D\uDD79\uFE0F");

            println("¿Es humano? (s/n)");
            String respuesta = sc.nextLine().trim().toLowerCase();

            if (respuesta.equals("s")) {
                println("¿Es hombre? (s/n)");
                respuesta = sc.nextLine().trim().toLowerCase();

                if (respuesta.equals("s")) {
                    println("¿Es un fontanero italiano? (s/n)");
                    respuesta = sc.nextLine().trim().toLowerCase();

                    if (respuesta.equals("s")) {
                        println("🎉 ¡Lo adiviné! Es Mario.");
                    } else {
                        println("¿Es calvo? (s/n)");
                        respuesta = sc.nextLine().trim().toLowerCase();

                        if (respuesta.equals("s")) {
                            println("🎉 ¡Lo adiviné! Es Kratos. ⚔");
                        } else {
                            println("🎉 ¡Lo adiviné! Es Link.");
                        }
                    }
                } else {
                    println("¿Es una cazatesoros? (s/n)");
                    respuesta = sc.nextLine().trim().toLowerCase();

                    if (respuesta.equals("s")) {
                        println("🎉 ¡Lo adiviné! Es Lara Croft.");
                    } else {println("¿Es una cazarrecompensas espacial? (s/n)");
                        respuesta = sc.nextLine().trim().toLowerCase();

                        if (respuesta.equals("s")) {
                            println("🎉 ¡Lo adiviné! Es Samus. \uD83D\uDC7E");
                        }else {
                            println("🎉 ¡Lo adiviné! Es Zelda.");
                        }
                    }
                }
            } else {
                println("¿Es un animal? (s/n)");
                respuesta = sc.nextLine().trim().toLowerCase();

                if (respuesta.equals("s")) {
                    println("¿Es un erizo azul? (s/n)");
                    respuesta = sc.nextLine().trim().toLowerCase();

                    if (respuesta.equals("s")) {
                        println("🎉 ¡Lo adiviné! Es Sonic.");
                    } else {
                        println("🎉 ¡Lo adiviné! Es Pikachu.");
                    }

                } else {
                    println("¿Es una pelota amarilla? (s/n)");
                    respuesta = sc.nextLine().trim().toLowerCase();
                    if (respuesta.equals("s")) {
                        println("🎉 ¡Muy fácil!, Es Pac-Man. \uD83D\uDFE1");
                    } else {
                        println("🎉 ¡Lo tengo!, Es Kirby. 🎉");

                }
            }
        }
    }
}
