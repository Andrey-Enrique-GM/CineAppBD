
package mx.itson.cineappbd.modelos;

// @author Andrey

import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.cineappbd.entidades.Sala;


public class SalaModel 
{
    
    Conexion con = new Conexion();
    
    
    public boolean crear(Sala sala)
    {
        try {
            con.query("INSERT INTO sala (nombre, capacidad) VALUES ('"
                    + sala.getNombre() + "', '"
                    + sala.getCapacidad() + "')");
            
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean editar(Sala sala)
    {
        try {
            con.query("UPDATE sala SET "
                    + "nombre = '" + sala.getNombre() + "', "
                    + "capacidad = '" + sala.getCapacidad() + "' "
                    + "WHERE id_sala = " + sala.getIdSala());
            
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean eliminar(Sala sala)
    {
        try {
            con.query("DELETE FROM sala WHERE id_sala = " + sala.getIdSala());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public ArrayList<Sala> listar()
    {
        ArrayList<Sala> lista = new ArrayList<>();
        ResultSet rs = con.select("SELECT * FROM sala");
        try {
            while (rs.next())
            {
                lista.add(new Sala(
                        rs.getInt("id_sala"),
                        rs.getString("nombre"),
                        rs.getInt("capacidad")
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(SalaModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }
    
    
    public Sala getForID(int id) 
    {
        Sala sala = null;
        ResultSet rs = con.select("SELECT * FROM sala WHERE id_sala = " + id);
        try {
            if (rs.next()) {
                sala = new Sala(
                    rs.getInt("id_sala"),
                    rs.getString("nombre"),
                    rs.getInt("capacidad")
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(SalaModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return sala;
    }
    
    
    public Sala buscarPorID(int id) 
    {
        Sala sala = null;
        try {
            ResultSet rs = con.select("SELECT * FROM sala WHERE id_sala = " + id);
            if (rs.next()) {
                sala = new Sala(
                        rs.getInt("id_sala"),
                        rs.getString("nombre"),
                        rs.getInt("capacidad")
                );
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sala;
    }
    
}
