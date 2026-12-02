package com.example.restaurantconceptual;

public class Recetas {
    private final int id; // 0 cuando es nuevo y PostgreSQL todavía no lo ha insertado
    private int idPlatillo;
    private int idIngrediente;
    private Double cantidad;

    public Recetas(int id, int idPlatillo, int idIngrediente, Double cantidad) {
        this.id = id;
        this.idPlatillo = idPlatillo;
        this.idIngrediente = idIngrediente;
        this.cantidad = cantidad;
    }

    public int getId() {
        return id;
    }

    public int getIdPlatillo() {
        return idPlatillo;
    }

    public void setIdPlatillo(int idPlatillo) {
        this.idPlatillo = idPlatillo;
    }

    public int getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(int idIngrediente) {
        this.idIngrediente = idIngrediente;
    }

    public Double getCantidad() {
        return cantidad;
    }

    public void setCantidad(Double cantidad) {
        this.cantidad = cantidad;
    }
}