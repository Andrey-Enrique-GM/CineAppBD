
package mx.itson.cineappbd.entidades;

// @author Andrey

public class Sala 
{
    
    // Atributos ----------
    private int idSala;
    private String nombre;
    private int capacidad;
    
    
    // Constructores ----------
    public Sala() {
    }
    
    public Sala(String nombre, int capacidad) {
        this.nombre = nombre;
        this.capacidad = capacidad;
    }
    
    public Sala(int idSala, String nombre, int capacidad) {
        this.idSala = idSala;
        this.nombre = nombre;
        this.capacidad = capacidad;
    }
    
    
    // toString ----------
    @Override
    public String toString() {
        return nombre;
    }
    
    
    // Getters y Setters ----------
    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
}
