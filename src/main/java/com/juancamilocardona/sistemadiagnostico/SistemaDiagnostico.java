package com.juancamilocardona.sistemadiagnostico;

import org.jpl7.Query;

public class SistemaDiagnostico {

    public static void main(String[] args) {
        // Cargar archivo Prolog
        String rules = "consult('prolog.pl')";
        Query q = new Query(rules);

        if (q.hasSolution()) {
            System.out.println("Prolog cargado correctamente");
        }

        // Cargar hechos dinámicos desde MySQL
        FactsBuilder.construirFactsEnfermedad();
        FactsBuilder.construirFactsCategoria();

        // Abrir ventana
        new Ventana();
    }
}