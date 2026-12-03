package com.example.restaurantconceptual;

import java.sql.Timestamp;

public class Reservacion {
    private final int id; // 0 cuando es nueva y PostgreSQL todavía no la ha insertado
    private Timestamp fechaReservacion;
    private int cantidadPersonas;
    private int numeroMesa;
    private int idCliente;

    public Reservacion(int id, Timestamp fechaReservacion, int cantidadPersonas, int numeroMesa, int idCliente) {
        this.id = id;
        this.fechaReservacion = fechaReservacion;
        this.cantidadPersonas = cantidadPersonas;
        this.numeroMesa = numeroMesa;
        this.idCliente = idCliente;
    }

    public int getId() {
        return id;
    }

    public Timestamp getFechaReservacion() {
        return fechaReservacion;
    }

    public void setFechaReservacion(Timestamp fechaReservacion) {
        this.fechaReservacion = fechaReservacion;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }
}