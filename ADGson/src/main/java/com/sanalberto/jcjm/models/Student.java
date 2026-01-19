package com.sanalberto.jcjm.models;

import java.util.List;

public class Student {
    private int idEstudiante;
    private String nombre;
    private String email;
    private boolean activo;
    private List<Subject> asignaturasMatriculadas;

    // Constructores
    public Student() {}

    public Student(int idEstudiante, String nombre, String email, boolean activo, List<Subject> asignaturasMatriculadas) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.email = email;
        this.activo = activo;
        this.asignaturasMatriculadas = asignaturasMatriculadas;
    }

    // Getters y Setters
    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<Subject> getAsignaturasMatriculadas() {
        return asignaturasMatriculadas;
    }

    public void setAsignaturasMatriculadas(List<Subject> asignaturasMatriculadas) {
        this.asignaturasMatriculadas = asignaturasMatriculadas;
    }
}
