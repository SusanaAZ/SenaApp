package com.example.sena.dto;

public class ContactoRequest {
    private String nombre;
    private String correo;
    private String mensaje;

    public ContactoRequest(String nombre, String correo, String mensaje) {
        this.nombre = nombre;
        this.correo = correo;
        this.mensaje = mensaje;
    }
}