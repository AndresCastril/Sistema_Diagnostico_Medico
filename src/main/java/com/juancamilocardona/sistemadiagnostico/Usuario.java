package com.juancamilocardona.sistemadiagnostico;

public class Usuario {
    private String documento;
    private String nombre;
    private Integer edad;
    
    public Usuario(){}

    public Usuario(String documento, String nombre, Integer edad) {
        this.documento = documento;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getEdad() {
        return edad;
    }
}
