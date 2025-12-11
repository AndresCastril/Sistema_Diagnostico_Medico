package com.juancamilocardona.sistemadiagnostico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EnfermedadDAO {
    
    public List<Enfermedad> obtenerTodas() throws SQLException {
        List<Enfermedad> lista = new ArrayList<>();
        Connection con = MySQLConnection.getInstance().getConnection();
        Statement st = null;
        ResultSet rs = null;
        
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM enfermedades");
            
            while (rs.next()) {
                lista.add(new Enfermedad(
                    rs.getString("nombre"),
                    rs.getString("sintomas"),
                    rs.getString("recomendacion"),
                    rs.getString("categoria")
                ));
            }
        } finally {
           
            if (rs != null) {
                try { rs.close(); } catch (SQLException ignored) {}
            }
            if (st != null) {
                try { st.close(); } catch (SQLException ignored) {}
            }
        }
        
        return lista;
    }
    public boolean insertar(Enfermedad e) throws SQLException {
        String sql = "INSERT INTO enfermedades (nombre, sintomas, recomendacion, categoria) VALUES (?, ?, ?, ?)";
        Connection con = MySQLConnection.getInstance().getConnection();
        PreparedStatement ps = null;
        
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getSintomas());
            ps.setString(3, e.getRecomendacion());
            ps.setString(4, e.getCategoria());
            
            int filas = ps.executeUpdate(); 
            return filas > 0;
        } finally {
            if (ps != null) {
                try { ps.close(); } catch (SQLException ignored) {}
            }
        }
    }
    
    public boolean actualizar(Enfermedad e) throws SQLException {
        String sql = "UPDATE enfermedades SET sintomas = ?, recomendacion = ?, categoria = ? WHERE nombre = ?";
        Connection con = MySQLConnection.getInstance().getConnection();
        PreparedStatement ps = null;
        
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, e.getSintomas());
            ps.setString(2, e.getRecomendacion());
            ps.setString(3, e.getCategoria());
            ps.setString(4, e.getNombre());
            
            int filas = ps.executeUpdate();
            return filas > 0;
        } finally {
            if (ps != null) {
                try { ps.close(); } catch (SQLException ignored) {}
            }
        }
    }
    
    public boolean eliminar(String nombre) throws SQLException {
        String sql = "DELETE FROM enfermedades WHERE nombre = ?";
        Connection con = MySQLConnection.getInstance().getConnection();
        PreparedStatement ps = null;
        
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            
            int filas = ps.executeUpdate();
            return filas > 0;
        } finally {
            if (ps != null) {
                try { ps.close(); } catch (SQLException ignored) {}
            }
        }
    }
}