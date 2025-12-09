
package mx.itson.cineappbd.modelos;

// @author Andrey

import java.sql.*;
import java.time.LocalDateTime;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.cineappbd.entidades.Funcion;


public class FuncionModel 
{
    
    Conexion con = new Conexion();
    
    
    public boolean crear(Funcion funcion)
    {
        try {
            con.query("INSERT INTO funcion (id_pelicula, id_sala, fecha_hora) VALUES ('"
                    + funcion.getIdPelicula() + "', '"
                    + funcion.getIdSala() + "', '"
                    + funcion.getFechaHora() + "')");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean editar(Funcion funcion)
    {
        try {
            con.query("UPDATE funcion SET "
                    + "id_pelicula = '" + funcion.getIdPelicula() + "', "
                    + "id_sala = '" + funcion.getIdSala() + "', "
                    + "fecha_hora = '" + funcion.getFechaHora() + "' "
                    + "WHERE id_funcion = " + funcion.getIdFuncion());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean eliminar(Funcion funcion)
    {
        try {
            con.query("DELETE FROM funcion WHERE id_funcion = " + funcion.getIdFuncion());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public ArrayList<Funcion> listar()
    {
        ArrayList<Funcion> lista = new ArrayList<>();
        ResultSet rs = con.select("SELECT * FROM funcion");
        try {
            while (rs.next())
            {
                Timestamp ts = rs.getTimestamp("fecha_hora");
                LocalDateTime fecha = ts.toLocalDateTime();
                lista.add(new Funcion(
                        rs.getInt("id_funcion"),
                        rs.getInt("id_pelicula"),
                        rs.getInt("id_sala"),
                        fecha
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(FuncionModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }
    
    
    public Funcion buscarPorID(int id) {
        Funcion funcion = null;
        ResultSet rs = con.select("SELECT * FROM funcion WHERE id_funcion = " + id);
        try {
            if (rs.next()) {
                LocalDateTime fecha = rs.getTimestamp("fecha_hora").toLocalDateTime();
                funcion = new Funcion(
                    rs.getInt("id_funcion"),
                    rs.getInt("id_pelicula"),
                    rs.getInt("id_sala"),
                    fecha
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(FuncionModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return funcion;
    }
    
}
