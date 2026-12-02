package com.example.restaurantconceptual;

public class Staff {
    private final int id; // 0 cuando es nuevo y PostgreSQL todavía no lo ha insertado
    private String codigoRol;
    private String nombre;
    private String apellidos;

    public Staff(int id, String codigoRol, String nombre, String apellidos) {
        this.id = id;
        this.codigoRol = codigoRol;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public int getId() {
        return id;
    }

    public String getCodigoRol() {
        return codigoRol;
    }

    public void setCodigoRol(String codigoRol) {
        this.codigoRol = codigoRol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
}