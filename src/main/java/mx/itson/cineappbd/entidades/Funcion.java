
package mx.itson.cineappbd.entidades;

// @author Andrey

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Funcion 
{
    
    // Atributos ----------
    private int idFuncion;
    private int idPelicula;
    private int idSala;
    private LocalDateTime fechaHora;
    
    
    // Constructores ----------
    public Funcion() {
    }
    
    public Funcion(int idPelicula, int idSala, LocalDateTime fechaHora) {
        this.idPelicula = idPelicula;
        this.idSala = idSala;
        this.fechaHora = fechaHora;
    }

    public Funcion(int idFuncion, int idPelicula, int idSala, LocalDateTime fechaHora) {
        this.idFuncion = idFuncion;
        this.idPelicula = idPelicula;
        this.idSala = idSala;
        this.fechaHora = fechaHora;
    }
    
    
    // toString ----------
    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM HH:mm");
        return idPelicula + " - " + idSala + " - " + fechaHora.format(f);
    }
    
    
    // Getters y Setters ----------
    public int getIdFuncion() {
        return idFuncion;
    }

    public void setIdFuncion(int idFuncion) {
        this.idFuncion = idFuncion;
    }

    public int getIdPelicula() {
        return idPelicula;
    }

    public void setIdPelicula(int idPelicula) {
        this.idPelicula = idPelicula;
    }

    public int getIdSala() {
        return idSala;
    }

    public void setIdSala(int idSala) {
        this.idSala = idSala;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
    
}
