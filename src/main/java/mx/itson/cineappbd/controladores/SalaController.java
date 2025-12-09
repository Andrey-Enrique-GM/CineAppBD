
package mx.itson.cineappbd.controladores;

// @author Andrey

import java.util.ArrayList;
import mx.itson.cineappbd.entidades.Sala;
import mx.itson.cineappbd.modelos.SalaModel;


public class SalaController 
{
    
    SalaModel modelo = new SalaModel();
    
    
    public boolean crear(Sala sala)
    {
        return modelo.crear(sala);
    }
    
    
    public boolean editar(Sala sala)
    {
        return modelo.editar(sala);
    }
    
    
    public boolean eliminar(Sala sala)
    {
        return modelo.eliminar(sala);
    }
    
    
    public ArrayList<Sala> listar()
    {
        return modelo.listar();
    }
    
    
    public Sala buscarPorID(int id)
    {
        return modelo.buscarPorID(id);
    }
    
    
}
