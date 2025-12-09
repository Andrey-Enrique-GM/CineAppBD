
package mx.itson.cineappbd.entidades;

// @author Andrey

public class Pelicula 
{
    
    // Atributos ----------
    private int idPelicula;
    private String titulo;
    private double precio;
    
    
    // Constructores ----------
    public Pelicula() {
    }
    
    public Pelicula(String titulo, double precio) {
        this.titulo = titulo;
        this.precio = precio;
    }

    public Pelicula(int idPelicula, String titulo, double precio) {
        this.idPelicula = idPelicula;
        this.titulo = titulo;
        this.precio = precio;
    }
    
    
    // toString ----------
    @Override
    public String toString() {
        return titulo;
    }
    
    
    // Getters y Setters ----------
    public int getIdPelicula() {
        return idPelicula;
    }

    public void setIdPelicula(int idPelicula) {
        this.idPelicula = idPelicula;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
}
