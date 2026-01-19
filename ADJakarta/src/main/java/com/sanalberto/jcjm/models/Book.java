package com.sanalberto.jcjm.models;

import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="libro")

public class Book {
    private String id;
    private String title;
    private String author;
    private Integer year;
    private String genre;

    public Book() {
    }
    @XmlAttribute(name="id")
    public String getId() {
        return id;
    }

    @XmlElement(name="titulo")
    public String getTitle() {
        return title;
    }

    @XmlElement(name = "autor")
    public String getAuthor() {
        return author;
    }

    @XmlElement(name = "año")
    public Integer getYear() {
        return year;
    }

    @XmlElement(name = "genero")
    public String getGenre() {
        return genre;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}
