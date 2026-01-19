package com.sanalberto.jcjm.services;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ComprobarRutaServices {


    //el método es non-static porque sólo tiene sentido para una instancia
    //la instancia será creada desde el menú correspondiente
    public boolean existeRuta(Path p){
        Boolean existe = false;
        if (Files.exists(p)){
            existe = true;
        }else{
            existe = false;
        }
        return existe;
    }
    public void esArchivo(Path p){
        if (existeRuta(p) && !Files.isDirectory(p)){}
    }

    public void hacerBackupCompleto(Path origen, Path destino) throws IOException {



    }
}