package com.example.restaurantconceptual;

import java.sql.Timestamp;

public class Orden {
    private final int id; // 0 cuando es nueva y PostgreSQL todavía no la ha insertado
    private int idStaff;
    private int numeroMesa;
    private Timestamp fechaHora;
    private String estado;

    public Orden(int id, int idStaff, int numeroMesa, Timestamp fechaHora, String estado) {
        this.id = id;
        this.idStaff = idStaff;
        this.numeroMesa = numeroMesa;
        this.fechaHora = fechaHora;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public int getIdStaff() {
        return idStaff;
    }

    public void setIdStaff(int idStaff) {
        this.idStaff = idStaff;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public Timestamp getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Timestamp fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}