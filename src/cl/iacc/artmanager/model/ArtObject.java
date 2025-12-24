package cl.iacc.artmanager.model;

import java.util.Date;

/**
 * Clase POJO (Plain Old Java Object) que representa un Objeto de Arte.
 * Mapea directamente la tabla 'ObjetosArte' de la base de datos.
 */
public class ArtObject {
    private int id;
    private String nombre;
    private String autor;
    private Date fechaCreacion;
    private String estiloArtistico;

    // Constructor vacío (necesario para algunas librerías y buenas prácticas)
    public ArtObject() {
    }

    // Constructor con todos los campos (útil para recuperar de la DB)
    public ArtObject(int id, String nombre, String autor, Date fechaCreacion, String estiloArtistico) {
        this.id = id;
        this.nombre = nombre;
        this.autor = autor;
        this.fechaCreacion = fechaCreacion;
        this.estiloArtistico = estiloArtistico;
    }

    // Constructor sin ID (útil para crear nuevos objetos antes de insertar en DB)
    public ArtObject(String nombre, String autor, Date fechaCreacion, String estiloArtistico) {
        this.nombre = nombre;
        this.autor = autor;
        this.fechaCreacion = fechaCreacion;
        this.estiloArtistico = estiloArtistico;
    }

    // Getters y Setters (Encapsulamiento)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstiloArtistico() {
        return estiloArtistico;
    }

    public void setEstiloArtistico(String estiloArtistico) {
        this.estiloArtistico = estiloArtistico;
    }

    @Override
    public String toString() {
        return "ArtObject{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", autor='" + autor + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", estiloArtistico='" + estiloArtistico + '\'' +
                '}';
    }
}