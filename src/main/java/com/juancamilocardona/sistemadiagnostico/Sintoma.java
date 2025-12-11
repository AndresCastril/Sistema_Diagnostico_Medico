package com.juancamilocardona.sistemadiagnostico;

public class Sintoma {

    private int id;
    private String codigo;
    private String descripcion;
    
    public Sintoma(){}

    public Sintoma(int id, String codigo, String descripcion) {
        this.id = id;
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
