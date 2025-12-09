
package mx.itson.cineappbd.modelos;

// @author Andrey

import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.cineappbd.entidades.Cliente;


public class ClienteModel 
{
    
    Conexion con = new Conexion();
    
    
    public boolean crear(Cliente cliente)
    {
        try {
            con.query("INSERT INTO cliente (nombre) VALUES ('"
                    + cliente.getNombre() + "')");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean editar(Cliente cliente)
    {
        try {
            con.query("UPDATE cliente SET "
                    + "nombre = '" + cliente.getNombre() + "' "
                    + "WHERE id_cliente = " + cliente.getIdCliente());
            
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean eliminar(Cliente cliente)
    {
        try {
            con.query("DELETE FROM cliente WHERE id_cliente = " + cliente.getIdCliente());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public ArrayList<Cliente> listar()
    {
        ArrayList<Cliente> lista = new ArrayList<>();
        ResultSet rs = con.select("SELECT * FROM cliente");
        try {
            while (rs.next())
            {
                lista.add(new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("nombre")
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }
    
    
    public Cliente buscarPorID(int id) {
        Cliente cliente = null;
        ResultSet rs = con.select("SELECT * FROM cliente WHERE id_cliente = " + id);
        try {
            if (rs.next()) {
                cliente = new Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("nombre")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(ClienteModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return cliente;
    }
    
}
