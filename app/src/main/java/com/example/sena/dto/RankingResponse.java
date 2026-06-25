package com.example.sena.dto;

public class RankingResponse {
    private Long usuarioId;
    private String nombre;
    private String username;
    private Integer avatar;
    private Integer puntos;
    private Integer nivel;

    public Long getUsuarioId() { return usuarioId; }
    public String getNombre() { return nombre; }
    public String getUsername() { return username; }
    public Integer getAvatar() { return avatar; }
    public Integer getPuntos() { return puntos; }
    public Integer getNivel() { return nivel; }
}