package com.example.sena.dto;

public class PremiumRequest {

    private String nombreTitular;
    private String ultimos4;
    private String marcaTarjeta;

    public PremiumRequest(String nombreTitular, String ultimos4, String marcaTarjeta) {
        this.nombreTitular = nombreTitular;
        this.ultimos4 = ultimos4;
        this.marcaTarjeta = marcaTarjeta;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public String getUltimos4() {
        return ultimos4;
    }

    public String getMarcaTarjeta() {
        return marcaTarjeta;
    }
}