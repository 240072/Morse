package com.sanalberto.jcjm.xml;

import org.dom4j.Document;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.lang.IO.println;

public class XML {
    Path p = Path.of("src/main/resources/concesionario.xml");
        if (Files.isReadable(p)) {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        try {
            DocumentBuilder db = dbf.newDocumentBuilder();
            try {
                Document document = (Document) db.parse(p.toFile());
            } catch (SAXException e) {
                throw new RuntimeException(e);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (IllegalArgumentException e) {
                throw new RuntimeException(e);
            }
        } catch (ParserConfigurationException e) {
            println("Ha habido un error en la libreria");
        }
    }
}
