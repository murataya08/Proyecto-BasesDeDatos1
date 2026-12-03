package com.example.restaurantconceptual;

public class Cliente {
    private final int id; //id debe ser único e inmutable
    private String nombre;
    private String apellidos;
    private String phoneNumber;
    private String cellphoneNumber;
    private String email;
    private String clienteDetalles;

    public Cliente(int id, String nombre, String apellidos, String phoneNumber, String cellphoneNumber, String email, String clienteDetalles) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.phoneNumber = phoneNumber;
        this.cellphoneNumber = cellphoneNumber;
        this.email = email;
        this.clienteDetalles = clienteDetalles;
    }

    public int getId() {
        return id;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCellphoneNumber() {
        return cellphoneNumber;
    }

    public void setCellphoneNumber(String cellphoneNumber) {
        this.cellphoneNumber = cellphoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getClienteDetalles() {
        return clienteDetalles;
    }

    public void setClienteDetalles(String clienteDetalles) {
        this.clienteDetalles = clienteDetalles;
    }


}