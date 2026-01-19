package com.sanalberto.jcjm.models;

import java.util.List;

public class HighSchool {
    private String centroEducativo;
    private String cursoAcademico;
    private List<Student> estudiantes;

    // Constructores
    public HighSchool() {}

    public HighSchool(String centroEducativo, String cursoAcademico, List<Student> estudiantes) {
        this.centroEducativo = centroEducativo;
        this.cursoAcademico = cursoAcademico;
        this.estudiantes = estudiantes;
    }

    // Getters y Setters
    public String getCentroEducativo() {
        return centroEducativo;
    }

    public void setCentroEducativo(String centroEducativo) {
        this.centroEducativo = centroEducativo;
    }

    public String getCursoAcademico() {
        return cursoAcademico;
    }

    public void setCursoAcademico(String cursoAcademico) {
        this.cursoAcademico = cursoAcademico;
    }

    public List<Student> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(List<Student> estudiantes) {
        this.estudiantes = estudiantes;
    }
}
