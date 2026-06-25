package com.example.sena.dto;

public class HistorialResponse {
    private Long id;
    private String tipo;
    private String titulo;
    private String descripcion;
    private Integer puntosGanados;
    private String fecha;

    public Long getId() { return id; }
    public String getTipo() { return tipo; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public Integer getPuntosGanados() { return puntosGanados; }
    public String getFecha() { return fecha; }
}