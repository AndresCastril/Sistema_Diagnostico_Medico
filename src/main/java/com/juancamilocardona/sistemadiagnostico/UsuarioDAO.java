package com.juancamilocardona.sistemadiagnostico;

import java.sql.*;

public class UsuarioDAO {

    public void insertar(Usuario usuario) {
        try {
            // Se obtiene la conexión a la base de datos
            Connection con = MySQLConnection.getInstance().getConnection();

            // Se crea el objeto Statement para ejecutar la consulta SQL
            Statement st = con.createStatement();

            // Se ejecuta la sentencia INSERT para almacenar el usuario
            st.executeUpdate(
                    "INSERT INTO usuarios(documento, nombre,edad) VALUES (" +
                            "'" + usuario.getDocumento()+ "', '" + usuario.getNombre() + "'," + usuario.getEdad() + ")"
            );

        } catch (Exception e) {
            // En caso de error, se imprime la traza para depuración
            e.printStackTrace();
        }
    }

 
    public Usuario obtenerPorDocumento(String documento) throws SQLException {
        // Se obtiene la conexión a la base de datos
        Connection con = MySQLConnection.getInstance().getConnection();

        // Se crea el objeto Statement para ejecutar la consulta
        Statement st = con.createStatement();

        // Se ejecuta la consulta para buscar el usuario por su documento
        ResultSet rs = st.executeQuery("SELECT * FROM usuarios WHERE documento='" + documento + "'");

        if (rs.next()) {
            return new Usuario(
                    rs.getString("documento"),
                    rs.getString("nombre"),
                    rs.getInt("edad")
            );
        }

        return null;
    }
}
