package DAOs;

import java.sql.Date;

public class Autor {
    private int autor_id;
    private String nombre_autor;
    private String nacionalidad;
    private Date fecha_nacimiento;
    private Date fecha_defuncion;

    public int getAutor_id() {
        return autor_id;
    }

    public void setAutor_id(int autor_id) {
        this.autor_id = autor_id;
    }

    public String getNombre_autor() {
        return nombre_autor;
    }

    public void setNombre_autor(String nombre_autor) {
        this.nombre_autor = nombre_autor;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public Date getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(Date fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public Date getFecha_defuncion() {
        return fecha_defuncion;
    }

    public void setFecha_defuncion(Date fecha_defuncion) {
        this.fecha_defuncion = fecha_defuncion;
    }
}
