package com.example.restaurantconceptual;

public class TipoIngrediente {
    private final String codigo;
    private String descripcion;

    public TipoIngrediente(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}