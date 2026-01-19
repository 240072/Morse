package com.sanalberto.jcjm;


import org.dom4j.Document;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.lang.IO.println;
import static java.lang.IO.readln;

public class XMLDOMApp {
    // Carga un archivo XML de Resources en un ArrayList de objetos que lo modelan usando DOM
    static void main() {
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
}
