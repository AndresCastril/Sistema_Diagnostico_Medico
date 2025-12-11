package com.juancamilocardona.sistemadiagnostico;

import org.jpl7.Query;
import org.jpl7.Term;

import java.util.Map;

public class PrologQueryExecutor {

    public static void createDynamicFact(String fact){

        Query q = new Query(fact);

        if (q.hasSolution()) {
            System.out.println("Hecho dinámico agregado: " + fact);
        }

        q.close();
    }

 
    public static String diagnosticar(String sintomas){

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
}
