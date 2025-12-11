package com.juancamilocardona.sistemadiagnostico;

public class Enfermedad {

    private String nombre;
    private String sintomas;
    private String recomendacion;
    private String categoria;
    
     public Enfermedad() {}

    public Enfermedad(String nombre, String sintomas, String recomendacion, String categoria) {
        this.nombre = nombre;
        this.sintomas = sintomas;
        this.recomendacion = recomendacion;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSintomas() {
        return sintomas;
    }

    public String getRecomendacion() {
        return recomendacion;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
}
