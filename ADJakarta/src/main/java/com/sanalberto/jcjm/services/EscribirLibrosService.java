package com.sanalberto.jcjm.services;

import com.sanalberto.jcjm.models.BookCatalog;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.nio.file.Path;
import java.nio.file.Paths;

public class EscribirLibrosService {
    public static String escribirLibros(){
        String mensaje="";

        final Path rutaDestino = Path.of("target/librosJAXB.xml"); // es la carpeta donde se debe guardar al utilizar Maven

        JAXBContext jaxbContext = null;
        try {
            LeerLibrosService leerLibrosService = new LeerLibrosService();
            jaxbContext = JAXBContext.newInstance(BookCatalog.class);

        Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
        jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        BookCatalog bookCatalogLeido = leerLibrosService.leerLibrosObjeto();
        jaxbMarshaller.marshal(bookCatalogLeido, rutaDestino.toFile());
        } catch (JAXBException e) {
            throw new RuntimeException(e);
        }
        return  mensaje;
    }
}
