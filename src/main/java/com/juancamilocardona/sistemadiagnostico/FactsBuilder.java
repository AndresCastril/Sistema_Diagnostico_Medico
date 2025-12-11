package com.juancamilocardona.sistemadiagnostico;

import java.sql.SQLException;
import java.util.List;
import org.jpl7.Query;

public class FactsBuilder {

    public static boolean construirFactsEnfermedad() {
        EnfermedadDAO dao = new EnfermedadDAO();
        try {
            List<Enfermedad> lista = dao.obtenerTodas();
            for (Enfermedad e : lista) {
                // Crear hecho enfermedad/3
                StringBuilder sb = new StringBuilder();
                sb.append("assertz(enfermedad(")
                    .append(e.getNombre().toLowerCase()).append(",")
                    .append("[").append(e.getSintomas()).append("],")
                    .append("'").append(e.getRecomendacion()).append("'))");
                PrologQueryExecutor.createDynamicFact(sb.toString());
            }
            System.out.println("Enfermedades cargadas: " + lista.size());
        } catch (SQLException e) {
            System.out.println("Error cargando enfermedades: " + e.getMessage());
        }
        return true;
    }

    public static boolean construirFactsCategoria() {
        EnfermedadDAO dao = new EnfermedadDAO();
        try {
            List<Enfermedad> lista = dao.obtenerTodas();
            for (Enfermedad e : lista) {
                // Crear hecho categoria/2
                StringBuilder sb = new StringBuilder();
                sb.append("assertz(categoria(")
                    .append(e.getNombre().toLowerCase()).append(",")
                    .append(e.getCategoria().toLowerCase()).append("))");
                PrologQueryExecutor.createDynamicFact(sb.toString());
            }
            System.out.println("Categorias cargadas: " + lista.size());
        } catch (SQLException e) {
            System.out.println("Error cargando categorias: " + e.getMessage());
        }
        return true;
    }
     public static void recargarTodo() {
        // 1. Limpiar hechos anteriores
        limpiarHechosEnfermedades();
        limpiarHechosCategorias();
        
        // 2. Recargar desde MySQL
        construirFactsEnfermedad();
        construirFactsCategoria();
        
        System.out.println("Base de conocimiento recargada desde MySQL");
    }
     
    private static void limpiarHechosEnfermedades() {
        Query q = new Query("retractall(enfermedad(_,_,_))");
        q.hasSolution();
        q.close();
    }
    
    
    private static void limpiarHechosCategorias() {
        Query q = new Query("retractall(categoria(_,_))");
        q.hasSolution();
        q.close();
    }
}