package DAOs;

public class Museo {
    private int museo_id;
    private String nombre_museo;
    private String ciudad;
    private String direccion;
    private int anio_fundacion;

    public int getMuseo_id() {
        return museo_id;
    }

    public void setMuseo_id(int museo_id) {
        this.museo_id = museo_id;
    }

    public String getNombre_museo() {
        return nombre_museo;
    }

    public void setNombre_museo(String nombre_museo) {
        this.nombre_museo = nombre_museo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getAnio_fundacion() {
        return anio_fundacion;
    }

    public void setAnio_fundacion(int anio_fundacion) {
        this.anio_fundacion = anio_fundacion;
    }
}
