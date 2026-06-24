package com.example.sena;

public class Mensaje
{
    private String texto;
    private boolean isUser;

    public Mensaje(String texto, boolean isUser) {
        this.texto = texto;
        this.isUser = isUser;
    }

    public String getTexto() {
        return texto;
    }
    public boolean isUser() {
        return isUser;
    }
}
