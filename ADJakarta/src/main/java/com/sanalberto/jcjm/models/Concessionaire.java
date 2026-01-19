package com.sanalberto.jcjm.models;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;

// PONER LA RUTA
@XmlRootElement(name="concesionario")

public class Concessionaire {
    private ArrayList<Coche> coches;

    public Concessionaire() {

    }

    @XmlElement(name="coche")
    public ArrayList<Coche> getCoches() {
        return coches;
    }

    public void setCoches(ArrayList<Coche> coches) {
        this.coches = coches;
    }
}
