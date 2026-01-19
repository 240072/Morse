package com.sanalberto.jcjm.services;

import com.sanalberto.jcjm.models.BookCatalog;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

import java.nio.file.Files;
import java.nio.file.Path;

import static java.lang.IO.println;

public class LeerLibrosService {
    public static String leerLibros(){
        String mensaje = "";
        // definimos como constante la ruta del archivo aunque deberia darla el usuario
        final Path ruta =Path.of("src/main/resources/libros.xml");
        if(Files.isReadable(ruta)){
            BookCatalog bookCatalog = new BookCatalog();
            JAXBContext jaxbContext; //  Comprobar dependencias
            try {
                jaxbContext = JAXBContext.newInstance(BookCatalog.class);
                Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller(); // este es para leer
                bookCatalog = (BookCatalog) jaxbUnmarshaller.unmarshal(ruta.toFile());
                mensaje="Libros leidos correctamente";
            } catch (JAXBException e) {
                mensaje = "Error al leer libros.xml, el archivo xml no tiene la estructura adecuada";
            }

        }
        return  mensaje;
    }
    public static BookCatalog leerLibrosObjeto(){
        String mensaje = "";
        BookCatalog bookCatalog = new BookCatalog();
        // definimos como constante la ruta del archivo aunque deberia darla el usuario
        final Path ruta =Path.of("src/main/resources/libros.xml");
        if(Files.isReadable(ruta)){

            JAXBContext jaxbContext; //  Comprobar dependencias
            try {
                jaxbContext = JAXBContext.newInstance(BookCatalog.class);
                Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller(); // este es para leer
                bookCatalog = (BookCatalog) jaxbUnmarshaller.unmarshal(ruta.toFile());
                mensaje="Libros leidos correctamente";
            } catch (JAXBException e) {
                mensaje = "Error al leer libros.xml, el archivo xml no tiene la estructura adecuada";
            }

        }
        return  bookCatalog;
    }
}
