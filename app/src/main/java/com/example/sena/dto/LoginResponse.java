package com.example.sena.dto;

public class LoginResponse {
    private String token;
    private UsuarioResponse usuario;

    public String getToken() { return token; }
    public UsuarioResponse getUsuario() { return usuario; }
}