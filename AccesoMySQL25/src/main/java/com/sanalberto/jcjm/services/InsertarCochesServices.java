package com.sanalberto.jcjm.services;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.nio.file.Path;

public class InsertarCochesServices {

    BufferedReader br;

    {
        try {
            br = new BufferedReader(new FileReader("coches.csv"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    String line;
    br.readLine();

    public static leerCSV(){

    }
}
