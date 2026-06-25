package com.example.sena.dto;

public class CambiarPasswordRequest {

    private String actual;
    private String nueva;
    private String confirmar;

    public CambiarPasswordRequest(String actual, String nueva, String confirmar) {
        this.actual = actual;
        this.nueva = nueva;
        this.confirmar = confirmar;
    }

    public String getActual() {
        return actual;
    }

    public String getNueva() {
        return nueva;
    }

    public String getConfirmar() {
        return confirmar;
    }
}