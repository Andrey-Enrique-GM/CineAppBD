
package mx.itson.cineappbd.entidades;

// @author Andrey

public class Cliente 
{
    
    // Atributos ----------
    private int idCliente;
    private String nombre;
    
    
    // Constructores ----------
    public Cliente() {
    }
    
    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public Cliente(int idCliente, String nombre) {
        this.idCliente = idCliente;
        this.nombre = nombre;
    }
    
    
    // toString ----------
    @Override
    public String toString() {
        return nombre;
    }
    
    
    // Getters y Setters ----------
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
}
