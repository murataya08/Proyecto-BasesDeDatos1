package com.example.restaurantconceptual;

public class Ingrediente {
    private final int id; // 0 cuando es nuevo y PostgreSQL todavía no lo ha insertado
    private String codigoTipo;
    private String nombre;

    public Ingrediente(int id, String codigoTipo, String nombre) {
        this.id = id;
        this.codigoTipo = codigoTipo;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getCodigoTipo() {
        return codigoTipo;
    }

    public void setCodigoTipo(String codigoTipo) {
        this.codigoTipo = codigoTipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
