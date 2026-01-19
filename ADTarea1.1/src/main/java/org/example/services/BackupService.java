package org.example.services;

import org.example.repository.GestorArchivos;

import java.io.IOException;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import static java.lang.IO.println;

public class BackupService {
    // creamos las variables constantes de los Path (rutas)
    private final Path original = Paths.get("src/main/resources/media");
    private final Path backupsDir = Paths.get("src/main/resources/backups");

    public BackupService() {
        // siempre que vamos a tocar ficheros debemos atraparlo en un try catch
        try {
            if (!Files.exists(backupsDir)) { // si el archivo no existe
                Files.createDirectory(backupsDir); // lo crea aquí
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // creamos una función para darle un nombre a nuestra carpeta.
    private String generarNombreCarpeta(String tipo) {
        String fechaHora = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        return tipo + "_" + fechaHora;
    }

    public void backupCompleto() {
        String nombre = generarNombreCarpeta("completo");
        Path destino = backupsDir.resolve(nombre);

        try {
            Files.createDirectory(destino);
            GestorArchivos.copiarCarpeta(original, destino);
            println("Backup completo creado en: " + destino);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void backupIncremental() {
        String nombre = generarNombreCarpeta("incremental");
        Path destino = backupsDir.resolve(nombre);

        try {
            Files.createDirectory(destino);

            List<Path> backupsPrevios = listarBackupsPrevios();

            Files.walk(original)
                    .filter(Files::isRegularFile)
                    .forEach(archivoOriginal -> {
                        boolean debeCopiarse = true;
                        for (Path backupPrevio : backupsPrevios) {
                            Path posibleArchivo = backupPrevio.resolve(original.relativize(archivoOriginal));
                            if (Files.exists(posibleArchivo)) {
                                try {
                                    if (GestorArchivos.sonIguales(archivoOriginal, posibleArchivo)) {
                                        debeCopiarse = false;
                                        break;
                                    }
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }

                        if (debeCopiarse) {
                            try {
                                Path destinoFinal = destino.resolve(original.relativize(archivoOriginal));
                                Files.createDirectories(destinoFinal.getParent());
                                Files.copy(archivoOriginal, destinoFinal, StandardCopyOption.REPLACE_EXISTING);
                                println("Copiado: " + archivoOriginal.getFileName());
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    });

            println("Backup incremental creado en: " + destino);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Path> listarBackupsPrevios() {
        List<Path> lista = new ArrayList<>();
        try (DirectoryStream<Path> ds = Files.newDirectoryStream(backupsDir)) {
            for (Path p : ds) {
                if (Files.isDirectory(p)) {
                    lista.add(p);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        lista.sort(Comparator.naturalOrder()); // ordenamos por la fecha en el nombre
        return lista;
    }
}
