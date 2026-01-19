package com.sanalberto.jcjm.models;

public class Subject {
    private String nombreAsignatura;
    private String codigo;
    private int creditos;
    private double notaFinal;

    // Constructores
    public Subject() {}

    public Subject(String nombreAsignatura, String codigo, int creditos, double notaFinal) {
        this.nombreAsignatura = nombreAsignatura;
        this.codigo = codigo;
        this.creditos = creditos;
        this.notaFinal = notaFinal;
    }

    // Getters y Setters
    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }
}
