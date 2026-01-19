package DAOs;

public class Cuadro {
    private int cuadroId;
    private String titulo;
    private int anio_creacion;
    private String tecnica;
    private int autor_id;
    private int museo_id;

    public int getCuadroId() {
        return cuadroId;
    }

    public void setCuadroId(int cuadroId) {
        this.cuadroId = cuadroId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnio_creacion() {
        return anio_creacion;
    }

    public void setAnio_creacion(int anio_creacion) {
        this.anio_creacion = anio_creacion;
    }

    public String getTecnica() {
        return tecnica;
    }

    public void setTecnica(String tecnica) {
        this.tecnica = tecnica;
    }

    public int getAutor_id() {
        return autor_id;
    }

    public void setAutor_id(int autor_id) {
        this.autor_id = autor_id;
    }

    public int getMuseo_id() {
        return museo_id;
    }

    public void setMuseo_id(int museo_id) {
        this.museo_id = museo_id;
    }
}
