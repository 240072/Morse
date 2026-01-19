package org.example.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;

public class GestorArchivos {
    public static void copiarCarpeta(Path origen, Path destino) throws IOException {
        Files.walk(origen).forEach(ruta -> {
            try {
                Path destinoFinal = destino.resolve(origen.relativize(ruta));
                if (Files.isDirectory(ruta)) {
                    if (!Files.exists(destinoFinal)) {
                        Files.createDirectories(destinoFinal);
                    }
                } else {
                    Files.copy(ruta, destinoFinal, StandardCopyOption.REPLACE_EXISTING);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    public static boolean sonIguales(Path r1, Path r2) throws IOException {
        if (Files.getLastModifiedTime(r1) != Files.getLastModifiedTime(r2)) {
            return false;
        }
        return Arrays.equals(Files.readAllBytes(r1), Files.readAllBytes(r2));
    }
}
