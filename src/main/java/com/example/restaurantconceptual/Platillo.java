package com.example.restaurantconceptual;

public class Platillo {
    private final int id; // 0 cuando es nuevo y PostgreSQL todavía no lo ha insertado
    private String descripcion;
    private Double precio;
    private int idMenu;


    public Platillo(int id, String descripcion, Double precio, int idMenu) {
        this.id = id;
        this.descripcion = descripcion;
        this.precio = precio;
        this.idMenu = idMenu;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

}