package com.juancamilocardona.sistemadiagnostico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DiagnosticoDAO {

    // Guardar en MySQL Y en Prolog
    public void guardar(String usuario, String enfermedad, String sintomas) {
        try {
            Connection con = MySQLConnection.getInstance().getConnection();
            Statement st = con.createStatement();
            st.executeUpdate(
                "INSERT INTO diagnosticos(usuario_documento,enfermedad,sintomas) VALUES (" +
                "'" + usuario + "','" + enfermedad + "','" + sintomas + "')"
            );
            st.close();

            // También guardar en Prolog
            PrologQueryExecutor.guardarHistorial(usuario, enfermedad, sintomas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Cargar historial de MySQL a Prolog (al iniciar el programa)
    public void cargarHistorialAProlog() {
        try {
            Connection con = MySQLConnection.getInstance().getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT usuario_documento, enfermedad, sintomas FROM diagnosticos");

            while (rs.next()) {
                String doc = rs.getString("usuario_documento");
                String enf = rs.getString("enfermedad");
                String sin = rs.getString("sintomas");
                PrologQueryExecutor.guardarHistorial(doc, enf, sin);
            }
            rs.close();
            st.close();
            System.out.println("Historial cargado a Prolog");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Exportar CSV (este sí puede usar MySQL porque es exportación de datos)
    public void exportarHistorialCSV(String documento, String rutaArchivo) {
        String sql = "SELECT d.id, d.usuario_documento, u.nombre AS nombre_usuario, d.enfermedad, d.sintomas " +
                     "FROM diagnosticos d, usuarios u " +
                     "WHERE d.usuario_documento = u.documento AND d.usuario_documento = ?";

        try {
            Connection con = MySQLConnection.getInstance().getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, documento);
            ResultSet rs = ps.executeQuery();

            try (java.io.PrintWriter pw = new java.io.PrintWriter(rutaArchivo)) {
                pw.println("id,usuario,nombre,enfermedad,sintomas");
                while (rs.next()) {
                    pw.printf("%d,%s,%s,%s,%s%n",
                        rs.getInt("id"),
                        rs.getString("usuario_documento"),
                        rs.getString("nombre_usuario"),
                        rs.getString("enfermedad"),
                        rs.getString("sintomas") == null ? "" : rs.getString("sintomas").replace(",", " "));
                }
            }
            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}