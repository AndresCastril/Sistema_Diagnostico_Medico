package com.juancamilocardona.sistemadiagnostico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SintomaDAO {

    
    public List<Sintoma> obtenerTodos() throws SQLException {

        // Lista donde se almacenarán todos los síntomas obtenidos
        List<Sintoma> lista = new ArrayList<>();

        // Consulta SQL para obtener todos los síntomas
        String sql = "SELECT id, codigo, descripcion FROM sintomas";

        // Se obtiene la conexión a la base de datos
        Connection con = MySQLConnection.getInstance().getConnection();

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            // Se ejecuta la consulta
            ps.execute();
            ResultSet rs = ps.getResultSet();

            // Se recorren los resultados y se crean los objetos Sintoma
            while (rs.next()) {
                int id = rs.getInt("id");
                String codigo = rs.getString("codigo");
                String descripcion = rs.getString("descripcion");

                lista.add(new Sintoma(id, codigo, descripcion));
            }

            // Se cierra el ResultSet
            rs.close();
        }

        // Se retorna la lista con todos los síntomas
        return lista;
    }
}
