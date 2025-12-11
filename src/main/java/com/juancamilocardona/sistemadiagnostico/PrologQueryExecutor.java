package com.juancamilocardona.sistemadiagnostico;

import org.jpl7.Query;
import org.jpl7.Term;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PrologQueryExecutor {

    public static void createDynamicFact(String fact) {
        Query q = new Query(fact);
        if (q.hasSolution()) {
            System.out.println("Hecho dinámico agregado: " + fact);
        }
        q.close();
    }

    public static String diagnosticar(String sintomas) {
        String rule = "coincide_sintomas(" + sintomas + ",Enfermedad,Recomendacion)";
        Query q = new Query(rule);

        if (!q.hasSolution()) {
            q.close();
            return diagnostico(sintomas);
        }

        Map<String, Term> sol = q.nextSolution();
        String enfermedad = sol.get("Enfermedad").toString();
        String recomendacion = sol.get("Recomendacion").toString().replace("'", "");
        q.close();

        return enfermedad + "|" + recomendacion;
    }

    private static String diagnostico(String sintomas) {
        String rule = "diagnostico(" + sintomas + ",Enfermedad,Recomendacion)";
        Query q = new Query(rule);

        if (!q.hasSolution()) {
            q.close();
            return null;
        }

        Map<String, Term> sol = q.nextSolution();
        String enfermedad = sol.get("Enfermedad").toString();
        String recomendacion = sol.get("Recomendacion").toString().replace("'", "");
        q.close();

        return enfermedad + "|" + recomendacion;
    }

    // Guardar historial en Prolog
    public static void guardarHistorial(String documento, String enfermedad, String sintomas) {
        String fact = "assertz(historial('" + documento + "'," + enfermedad + ",'" + sintomas + "'))";
        Query q = new Query(fact);
        q.hasSolution();
        q.close();
    }

    // Obtener historial desde Prolog
    public static List<String[]> obtenerHistorial(String documento) {
        List<String[]> lista = new ArrayList<>();
        String rule = "obtener_historial('" + documento + "',Enfermedad,Sintomas)";
        Query q = new Query(rule);

        while (q.hasMoreSolutions()) {
            Map<String, Term> sol = q.nextSolution();
            String enf = sol.get("Enfermedad").toString();
            String sin = sol.get("Sintomas").toString().replace("'", "");
            lista.add(new String[]{enf, sin});
        }
        q.close();
        return lista;
    }

    // Obtener resumen desde Prolog (enfermedad + categoria + recomendacion)
    public static List<String[]> obtenerResumen(String documento) {
        List<String[]> lista = new ArrayList<>();
        List<String> enfermedadesYaContadas = new ArrayList<>();

        // Primero obtenemos todas las enfermedades del historial
        String rule = "obtener_historial('" + documento + "',Enfermedad,_)";
        Query q = new Query(rule);

        while (q.hasMoreSolutions()) {
            Map<String, Term> sol = q.nextSolution();
            String enf = sol.get("Enfermedad").toString();

            if (!enfermedadesYaContadas.contains(enf)) {
                enfermedadesYaContadas.add(enf);

                // Contar cuantas veces aparece
                int veces = contarEnfermedad(documento, enf);

                // Obtener categoria y recomendacion
                String[] info = obtenerInfoEnfermedad(enf);

                if (info != null) {
                    lista.add(new String[]{enf, info[0], info[1], String.valueOf(veces)});
                }
            }
        }
        q.close();
        return lista;
    }

    private static int contarEnfermedad(String documento, String enfermedad) {
        int count = 0;
        String rule = "obtener_historial('" + documento + "'," + enfermedad + ",_)";
        Query q = new Query(rule);
        while (q.hasMoreSolutions()) {
            q.nextSolution();
            count++;
        }
        q.close();
        return count;
    }

    private static String[] obtenerInfoEnfermedad(String enfermedad) {
        String rule = "categoria(" + enfermedad + ",Categoria),enfermedad(" + enfermedad + ",_,Recomendacion)";
        Query q = new Query(rule);

        if (q.hasSolution()) {
            Map<String, Term> sol = q.nextSolution();
            String cat = sol.get("Categoria").toString();
            String rec = sol.get("Recomendacion").toString().replace("'", "");
            q.close();
            return new String[]{cat, rec};
        }
        q.close();
        return null;
    }
}