
package mx.itson.cineappbd.entidades;

// @author Andrey

import java.time.LocalDateTime;


public class Boleto 
{
    
    // Atributos ----------
    private int idBoleto;
    private int idCliente;
    private int idFuncion;
    private double total;
    private LocalDateTime fechaCompra;
    
    
    // Constructores ----------
    public Boleto() {
    }
    
    public Boleto(int idCliente, int idFuncion, double total, LocalDateTime fechaCompra) {
        this.idCliente = idCliente;
        this.idFuncion = idFuncion;
        this.total = total;
        this.fechaCompra = fechaCompra;
    }

    public Boleto(int idBoleto, int idCliente, int idFuncion, double total, LocalDateTime fechaCompra) {
        this.idBoleto = idBoleto;
        this.idCliente = idCliente;
        this.idFuncion = idFuncion;
        this.total = total;
        this.fechaCompra = fechaCompra;
    }
    
    
    // toString ----------
    @Override
    public String toString() {
        return "Boleto { cliente=" + idCliente + ", funcion=" + idFuncion + ", total=$" + total + " }";
    }
    
    
    // Getters y Setters ----------
    public int getIdBoleto() {
        return idBoleto;
    }

    public void setIdBoleto(int idBoleto) {
        this.idBoleto = idBoleto;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdFuncion() {
        return idFuncion;
    }

    public void setIdFuncion(int idFuncion) {
        this.idFuncion = idFuncion;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDateTime getFechaCompra() {
        return fechaCompra;
    }

    public void setFechaCompra(LocalDateTime fechaCompra) {
        this.fechaCompra = fechaCompra;
    }
    
}
