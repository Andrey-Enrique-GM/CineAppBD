
package mx.itson.cineappbd.controladores;

// @author Andrey

import java.util.ArrayList;
import mx.itson.cineappbd.entidades.Cliente;
import mx.itson.cineappbd.modelos.ClienteModel;


public class ClienteController 
{
    
    ClienteModel modelo = new ClienteModel();
    
    
    public boolean crear(Cliente cliente)
    {
        return modelo.crear(cliente);
    }
    
    
    public boolean editar(Cliente cliente)
    {
        return modelo.editar(cliente);
    }
    
    
    public boolean eliminar(Cliente cliente)
    {
        return modelo.eliminar(cliente);
    }
    
    
    public ArrayList<Cliente> listar()
    {
        return modelo.listar();
    }
    
    
    public Cliente buscarPorID(int id)
    {
        return modelo.buscarPorID(id);
    }

    
}
