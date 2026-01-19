package com.sanalberto.jcjm.controllers;

import com.google.gson.Gson;
import com.sanalberto.jcjm.models.HighSchool;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LeerInstituto {
    public static String leerInstitutoJson(Path path) {
        String mensaje = "";
        if (Files.isReadable(path)) {
            HighSchool highSchool;
            try {
                String highSchoolJsonString = Files.readString(path);
                Gson gson = new Gson();
                highSchool = gson.fromJson(highSchoolJsonString, HighSchool.class);
                mensaje= "Instituto " + highSchool.getCentroEducativo() + " cargado correctamente";
            } catch (IOException e) {
                mensaje = "Ocurrió un erro al leer el archivo";
            }

        }
        return mensaje;
    }
}
