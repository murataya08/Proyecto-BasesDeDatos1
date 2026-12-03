package com.example.restaurantconceptual;

import java.sql.Timestamp;

public class Menu {
    private final int id; // 0 cuando es nuevo y PostgreSQL todavía no lo ha insertado
    private Timestamp fechaCreacion;

    public Menu(int id, Timestamp fechaCreacion) {
        this.id = id;
        this.fechaCreacion = fechaCreacion;
    }

    public int getId() {
        return id;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}