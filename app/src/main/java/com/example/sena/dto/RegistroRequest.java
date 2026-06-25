package com.example.sena.dto;

public class RegistroRequest {
    private String nombre;
    private String username;
    private String correo;
    private String password;

    public RegistroRequest(String nombre, String username, String correo, String password) {
        this.nombre = nombre;
        this.username = username;
        this.correo = correo;
        this.password = password;
    }
}