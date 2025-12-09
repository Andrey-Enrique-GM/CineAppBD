
package mx.itson.cineappbd.modelos;

// @author Andrey

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import mx.itson.cineappbd.entidades.Boleto;


public class BoletoModel 
{
    
    Conexion con = new Conexion();
    
    
    public boolean crear(Boleto boleto)
    {
        try {
            con.query("INSERT INTO boleto (id_cliente, id_funcion, total, fecha_compra) VALUES ('"
                    + boleto.getIdCliente() + "', '"
                    + boleto.getIdFuncion() + "', '"
                    + boleto.getTotal() + "', '"
                    + boleto.getFechaCompra() + "')");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean editar(Boleto boleto)
    {
        try {
            con.query("UPDATE boleto SET "
                    + "id_cliente = '" + boleto.getIdCliente() + "', "
                    + "id_funcion = '" + boleto.getIdFuncion() + "', "
                    + "total = '" + boleto.getTotal() + "', "
                    + "fecha_compra = '" + boleto.getFechaCompra() + "' "
                    + "WHERE id_boleto = " + boleto.getIdBoleto());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public boolean eliminar(Boleto boleto)
    {
        try {
            con.query("DELETE FROM boleto WHERE id_boleto = " + boleto.getIdBoleto());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public ArrayList<Boleto> listar()
    {
        ArrayList<Boleto> lista = new ArrayList<>();
        ResultSet rs = con.select("SELECT * FROM boleto");
        try {
            while (rs.next())
            {
                Timestamp ts = rs.getTimestamp("fecha_compra");
                LocalDateTime fechaCompra = ts.toLocalDateTime();
                lista.add(new Boleto(
                        rs.getInt("id_boleto"),
                        rs.getInt("id_cliente"),
                        rs.getInt("id_funcion"),
                        rs.getDouble("total"),
                        fechaCompra
                ));
            }
        } catch (SQLException ex) {
            Logger.getLogger(BoletoModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lista;
    }
    
    
    public Boleto buscarPorID(int id) {
        Boleto boleto = null;
        ResultSet rs = con.select("SELECT * FROM boleto WHERE id_boleto = " + id);
        try {
            if (rs.next()) {
                LocalDateTime fecha = rs.getTimestamp("fecha_compra").toLocalDateTime();
                boleto = new Boleto(
                    rs.getInt("id_boleto"),
                    rs.getInt("id_cliente"),
                    rs.getInt("id_funcion"),
                    rs.getDouble("total"),
                    fecha
                );
            }
        } catch (SQLException ex) {
            Logger.getLogger(BoletoModel.class.getName()).log(Level.SEVERE, null, ex);
        }
        return boleto;
    }
    
}
