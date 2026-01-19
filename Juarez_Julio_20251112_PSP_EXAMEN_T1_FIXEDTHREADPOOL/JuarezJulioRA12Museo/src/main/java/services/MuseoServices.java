package services;

import DAOs.Cuadro;
import repository.InsertarCuadroDB;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MuseoServices {
    public static StringBuilder insertarCuadroService(){
        Path path = Path.of("src/main/resources/cuadros.xml");
        StringBuilder respuestaCliente = new StringBuilder();
        Cuadro cuadroAux;
        InsertarCuadroDB insertarCuadroDB = new InsertarCuadroDB();
        if (Files.isReadable(path)) {
            try {
                List<String> cuadrosXML = Files.readAllLines(path);
                cuadrosXML.removeFirst();
                for (String cuadroXML : cuadrosXML) {
                    cuadroAux = new Cuadro();
                    cuadroAux.setTitulo(cuadroXML.split(",")[0]);
                    cuadroAux.setAnio_creacion(Integer.parseInt(cuadroXML.split(",")[1]));
                    cuadroAux.setTecnica(cuadroXML.split(",")[2]);
                    cuadroAux.setAutor_id(Integer.parseInt(cuadroXML.split(",")[3]));
                    cuadroAux.setMuseo_id(Integer.parseInt(cuadroXML.split(",")[4]));
                    if (insertarCuadroDB.insertarCuadro(cuadroAux)){
                        respuestaCliente.append("Cuadro ").append(cuadroAux.getTitulo()).append(" insertado correctamente \n");
                    }else{
                        respuestaCliente.append("Cuadro ").append(cuadroAux.getTitulo()).append(" NO insertado correctamente \n");
                    }
                }
            } catch (IOException e) {
                respuestaCliente.append("Error al leer el archivo");
            }
        }else{
            respuestaCliente.append("Error de lectura del archivo csv. ");
        }
        return respuestaCliente;
}

    public static void insetarCuadrosServices (){
        InsertarCuadroDB insertarCuadroDB = new InsertarCuadroDB();
        Cuadro cuadro = new Cuadro();
        Path path = Path.of("src/main/resources/cuadros.xml");
        Files.isReadable(path);
        insertarCuadroDB.insertarCuadro(cuadro);

    }



}
