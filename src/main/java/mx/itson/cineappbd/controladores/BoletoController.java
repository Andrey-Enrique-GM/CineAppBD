
package mx.itson.cineappbd.controladores;

// @author Andrey

import java.util.ArrayList;
import mx.itson.cineappbd.entidades.Boleto;
import mx.itson.cineappbd.modelos.BoletoModel;


public class BoletoController 
{
    
    BoletoModel modelo = new BoletoModel();
    
    
    public boolean crear(Boleto boleto)
    {
        return modelo.crear(boleto);
    }
    
    
    public boolean editar(Boleto boleto)
    {
        return modelo.editar(boleto);
    }
    
    
    public boolean eliminar(Boleto boleto)
    {
        return modelo.eliminar(boleto);
    }
    
    
    public ArrayList<Boleto> listar()
    {
        return modelo.listar();
    }
    
    
    public Boleto buscarPorID(int id)
    {
        return modelo.buscarPorID(id);
    }

    
}
