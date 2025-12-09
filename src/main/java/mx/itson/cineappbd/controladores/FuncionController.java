
package mx.itson.cineappbd.controladores;

// @author Andrey

import java.util.ArrayList;
import mx.itson.cineappbd.entidades.Funcion;
import mx.itson.cineappbd.modelos.FuncionModel;


public class FuncionController 
{
    
    FuncionModel modelo = new FuncionModel();
    
    
    public boolean crear(Funcion funcion)
    {
        return modelo.crear(funcion);
    }
    
    
    public boolean editar(Funcion funcion)
    {
        return modelo.editar(funcion);
    }
    
    
    public boolean eliminar(Funcion funcion)
    {
        return modelo.eliminar(funcion);
    }
    
    
    public ArrayList<Funcion> listar()
    {
        return modelo.listar();
    }
    
    
    public Funcion buscarPorID(int id)
    {
        return modelo.buscarPorID(id);
    }

    
}
