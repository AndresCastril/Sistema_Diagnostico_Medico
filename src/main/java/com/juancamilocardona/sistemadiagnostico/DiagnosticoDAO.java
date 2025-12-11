package com.juancamilocardona.sistemadiagnostico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DiagnosticoDAO {

    public void guardar(String usuario, String enfermedad, String sintomas) {
        try {
            // Se obtiene la conexión a la base de datos
            Connection con = MySQLConnection.getInstance().getConnection();

            // Se crea un objeto Statement para ejecutar la consulta SQL
            Statement st = con.createStatement();

            // Se ejecuta la sentencia INSERT para guardar el diagnóstico
            st.executeUpdate(
                    "INSERT INTO diagnosticos(usuario_documento,enfermedad,sintomas) VALUES (" +
                            "'" + usuario + "','" + enfermedad + "','" + sintomas + "')"
            );

        } catch (Exception e) {
            // En caso de error, se imprime la traza para facilitar la depuración
            e.printStackTrace();
        }
    }

    
    public ResultSet obtenerPorUsuario(String usuario) {
        try {
           
            Connection con = MySQLConnection.getInstance().getConnection();
            Statement st = con.createStatement();
            return st.executeQuery(
                    "SELECT * FROM diagnosticos WHERE usuario_documento='" + usuario + "'"
            );

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

 
    public List<ResumenDiagnostico> obtenerResumenPorUsuario(String usuarioDocumento) {

        List<ResumenDiagnostico> lista = new ArrayList<>();

        String sql = """
                SELECT 
                    e.nombre,
                    e.categoria,
                    e.recomendacion,
                    COUNT(*) AS veces
                FROM diagnosticos d, enfermedades e
                WHERE d.enfermedad = e.nombre
                AND d.usuario_documento = ?
                GROUP BY e.nombre, e.categoria, e.recomendacion
                ORDER BY veces DESC
                """;

        
        try {
            
            Connection con = MySQLConnection.getInstance().getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuarioDocumento);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String enf = rs.getString("nombre");
                String cat = rs.getString("categoria");
                String rec = rs.getString("recomendacion");
                int veces = rs.getInt("veces");

                lista.add(new ResumenDiagnostico(enf, cat, rec, veces));
            }

        } catch (Exception e) {
            // En caso de error, se imprime la traza de la excepción
            e.printStackTrace();
        }

        return lista;
    }


    public void exportarHistorialCSV(String documento, String rutaArchivo) {

        String sql =
                "SELECT " +
                        "    d.id, " +
                        "    d.usuario_documento, " +
                        "    u.nombre AS nombre_usuario, " +
                        "    d.enfermedad, " +
                        "    d.sintomas " +
                        "FROM diagnosticos d, usuarios u " +
                        "WHERE d.usuario_documento = u.documento " +
                        "  AND d.usuario_documento = ?";

        try {
            // Se obtiene la conexión a la base de datos
            Connection con = MySQLConnection.getInstance().getConnection();
            // Se prepara la consulta SQL con el documento del usuario como parámetro
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, documento);

            // Se ejecuta la consulta (usando execute por compatibilidad con el driver)
            ps.execute();
            ResultSet rs = ps.getResultSet();

            // Se crea el archivo CSV en la ruta indicada
            try (java.io.PrintWriter pw = new java.io.PrintWriter(rutaArchivo)) {
                // Se escribe la cabecera del archivo
                pw.println("id,usuario,nombre,enfermedad,sintomas");

                // Se recorren los resultados y se escriben en el archivo
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String user = rs.getString("usuario_documento");
                    String nombre = rs.getString("nombre_usuario");
                    String enf = rs.getString("enfermedad");
                    String sin = rs.getString("sintomas");

                    // Se escriben los datos en formato CSV
                    pw.printf("%d,%s,%s,%s,%s%n",
                            id,
                            user,
                            nombre,
                            enf,
                            sin == null ? "" : sin.replace(",", " "));
                }
            }

            // Cerramos los recursos utilizados
            rs.close();
            ps.close();

        } catch (Exception e) {
            // En caso de error, se imprime la traza para depuración
            e.printStackTrace();
        }
    }

}
