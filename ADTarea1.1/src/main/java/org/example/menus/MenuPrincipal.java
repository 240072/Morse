package org.example.menus;

import org.example.services.BackupService;

import java.util.Scanner;

import static java.lang.IO.print;
import static java.lang.IO.println;

public class MenuPrincipal {
    Scanner sc = new Scanner(System.in);
    BackupService backupService = new BackupService();

    public void muestraMenu() {
        int opcion = 0;

        while (opcion != 3) {
            println("1. Backup completo");
            println("2. Backup incremental");
            println("3. Salir");
            print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    backupService.backupCompleto();
                case 2:
                    backupService.backupIncremental();
                case 3:
                    println("¡Hasta Pronto!");
                    System.exit(0);
                default:
                    println("Opción no válida.");
            }
        }
    }
}

