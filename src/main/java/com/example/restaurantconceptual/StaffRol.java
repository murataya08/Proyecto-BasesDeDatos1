package com.example.restaurantconceptual;

public class StaffRol {
    private final String codigo; //id debe ser único e inmutable
    private String descripcion;

    public StaffRol(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

}

