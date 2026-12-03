package com.example.restaurantconceptual;

public class DetalleOrden {
    private final int id; // 0 cuando es nuevo y PostgreSQL todavía no lo ha insertado
    private int idPlatillo;
    private int idOrden;
    private int cantidad;
    private String comentarios;

    public DetalleOrden(int id, int idPlatillo, int idOrden, int cantidad, String comentarios) {
        this.id = id;
        this.idPlatillo = idPlatillo;
        this.idOrden = idOrden;
        this.cantidad = cantidad;
        this.comentarios = comentarios;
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

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }
}
