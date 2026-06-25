package com.example.sena.dto;

public class SumarPuntosRequest {
    private Integer puntos;
    private String tipo;
    private String titulo;
    private String descripcion;

    public SumarPuntosRequest(Integer puntos, String tipo, String titulo, String descripcion) {
        this.puntos = puntos;
        this.tipo = tipo;
        this.titulo = titulo;
        this.descripcion = descripcion;
    }
}