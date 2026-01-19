package com.sanalberto.jcjm.models;

import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.Date;

@XmlRootElement(name="coche")
public class Coche {
    private Integer id;
    private String brand;
    private String model;
    private String cilindrada;
    private Date entryDate;

    public Coche() {
    }
    @XmlAttribute(name="id")
    public Integer getId() {
        return id;
    }

    @XmlElement(name="marca")
    public String getBrand() {
        return brand;
    }

    @XmlElement(name="modelo")
    public String getModel() {
        return model;
    }

    @XmlElement(name="cilindrada")
    public String getCilindrada() {
        return cilindrada;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }
}
