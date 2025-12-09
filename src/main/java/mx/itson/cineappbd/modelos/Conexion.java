
package mx.itson.cineappbd.modelos;

// @author Andrey

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Conexion 
{
    
    String usuario = "root";
    String clave = "---";
    String url = "jdbc:mariadb://localhost:3306/cineapp_db";

    Connection con;
    Statement stmt;
    ResultSet rs;

    
    public Conexion() 
    {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            con = DriverManager.getConnection(url, usuario, clave);
            stmt = con.createStatement();
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    public int query(String consulta)
    {
        try {
            return stmt.executeUpdate(consulta);
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
            return 0;
        }
    }
    
    
    public ResultSet select(String consulta)
    {
        try {
            rs = stmt.executeQuery(consulta);
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return rs;
    }
    
    
    public static void main(String[] args)
    {
        Conexion test = new Conexion();
        
        ResultSet rs = test.select("SELECT * FROM pelicula");
        
        try {
            while (rs.next()) {
                System.out.println(rs.getInt("id_pelicula") + " - " + rs.getString("titulo"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
