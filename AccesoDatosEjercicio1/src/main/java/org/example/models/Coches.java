package org.example.models;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.swing.text.Document;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class Coches {
    Path p = Path.of("");
    ArrayList<Coche> coches = new ArrayList<>();
    DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();


    {
        try {
            DocumentBuilder db; = dbf.newDocumentBuilder();
            Document document = db.parse(p.toFile());
            NodeList nodosCoche = ((org.w3c.dom.Document) document).getElementsByTagName("coche");
            Coche cocheAux;
            for (int i = 0; i < nodosCoche.getLength(); i++) {
                Node nodeCoche = nodosCoche.item(i);
                Element elCoche = (Element) nodeCoche;
                cocheAux = new Coche();
                cocheAux.setMarca(elCoche.getElementsByTagName("marca").item(0).getTextContent());
                cocheAux.setCilindrada(elCoche.getElementsByTagName("cilindrada").item(0).getTextContent());
                cocheAux.setModelo(elCoche.getElementsByTagName("modelo").item(0).getTextContent());
                cocheAux.setId(Integer.parseInt(elCoche.getAtribute("id")));
            }

        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        }
    }





}
