package com.juancamilocardona.sistemadiagnostico;

public class ResumenDiagnostico {
    private String enfermedad;
    private String categoria;
    private String recomendacion;
    private int veces;

    public ResumenDiagnostico(){}
    public ResumenDiagnostico(String enfermedad, String categoria, String recomendacion, int veces) {
        this.enfermedad = enfermedad;
        this.categoria = categoria;
        this.recomendacion = recomendacion;
        this.veces = veces;
    }

    public String getEnfermedad() { return enfermedad; }
    public String getCategoria() { return categoria; }
    public String getRecomendacion() { return recomendacion; }
    public int getVeces() { return veces; }
}
