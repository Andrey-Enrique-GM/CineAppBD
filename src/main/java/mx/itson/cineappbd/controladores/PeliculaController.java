
package mx.itson.cineappbd.controladores;

// @author Andrey

import java.util.ArrayList;
import mx.itson.cineappbd.entidades.Pelicula;
import mx.itson.cineappbd.modelos.PeliculaModel;


public class PeliculaController 
{
    
    PeliculaModel modelo = new PeliculaModel();
    
    
    public boolean crear(Pelicula pelicula)
    {
        return modelo.crear(pelicula);
    }
    
    
    public boolean editar(Pelicula pelicula)
    {
        return modelo.editar(pelicula);
    }
    
    
    public boolean eliminar(Pelicula pelicula)
    {
        return modelo.eliminar(pelicula);
    }
    
    
    public ArrayList<Pelicula> listar()
    {
        return modelo.listar();
    }
    
    
    public Pelicula buscarPorID(int id) 
    {
        return modelo.buscarPorID(id);
    }
    
    
}
