
package mx.itson.cineappbd.modelos;

// @author Andrey

import java.sql.*;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.cineappbd.entidades.Pelicula;


public class PeliculaModel 
{
    
    Conexion con = new Conexion();
    
    
    public boolean crear(Pelicula pelicula)
    {
        try {
            con.query("INSERT INTO pelicula (titulo, precio) VALUES ('"
                    + pelicula.getTitulo() + "', '"
                    + pelicula.getPrecio() + "')");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean editar(Pelicula pelicula)
    {
        try {
            con.query("UPDATE pelicula SET "
                    + "titulo = '" + pelicula.getTitulo() + "', "
                    + "precio = '" + pelicula.getPrecio() + "' "
                    + "WHERE id_pelicula = " + pelicula.getIdPelicula());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean eliminar(Pelicula pelicula)
    {
        try {
            con.query("DELETE FROM pelicula WHERE id_pelicula = " + pelicula.getIdPelicula());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public ArrayList<Pelicula> listar()
    {
        ArrayList<Pelicula> lista = new ArrayList<>();
        ResultSet rs = con.select("SELECT * FROM pelicula");
        try {
            while (rs.next())
            {
                lista.add(new Pelicula(
                        rs.getInt("id_pelicula"),
                        rs.getString("titulo"),
                        rs.getDouble("precio")
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(PeliculaModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }
    
    
    public Pelicula buscarPorID(int id) {
        Pelicula pelicula = null;
        try {
            ResultSet rs = con.select("SELECT * FROM pelicula WHERE id_pelicula = " + id);
            if (rs.next()) {
                pelicula = new Pelicula(
                        rs.getInt("id_pelicula"),
                        rs.getString("titulo"),
                        rs.getDouble("precio")
                );
            }
            rs.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pelicula;
    }
    
}
