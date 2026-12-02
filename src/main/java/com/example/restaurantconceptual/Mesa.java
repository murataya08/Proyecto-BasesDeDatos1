package com.example.restaurantconceptual;

public class Mesa {
    private final int numero;
    private String detalles;

    public Mesa(int numero, String detalles) {
        this.numero = numero;
        this.detalles = detalles;
    }

    public int getNumero() {
        return numero;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }
}