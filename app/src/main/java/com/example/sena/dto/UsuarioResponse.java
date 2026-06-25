package com.example.sena.dto;

public class UsuarioResponse {
    private Long id;
    private String nombre;
    private String username;
    private String correo;
    private Integer avatar;

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getUsername() { return username; }
    public String getCorreo() { return correo; }
    public Integer getAvatar() { return avatar; }
}