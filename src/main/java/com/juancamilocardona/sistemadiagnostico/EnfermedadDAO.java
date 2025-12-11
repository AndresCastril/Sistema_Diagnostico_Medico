package com.juancamilocardona.sistemadiagnostico;

import java.sql.Connection;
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
}