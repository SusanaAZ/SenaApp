package com.example.sena;

import android.text.TextUtils;

public class Senia {

    private final String palabra;
    private final int imagenResId;
    private final String descripcion;

    public Senia(String palabra, int imagenResId) {
        this(palabra, imagenResId, "");
    }

    public Senia(String palabra, int imagenResId, String descripcion) {
        this.palabra = limpiar(palabra);
        this.imagenResId = imagenResId;
        this.descripcion = limpiar(descripcion);
    }

    public String getPalabra() {
        return palabra;
    }

    public int getImagenResId() {
        return imagenResId;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean tieneImagen() {
        return imagenResId != 0;
    }

    public boolean tieneDescripcion() {
        return !TextUtils.isEmpty(descripcion);
    }

    private String limpiar(String valor) {
        if (valor == null) {
            return "";
        }

        return valor.trim();
    }

    @Override
    public String toString() {
        if (TextUtils.isEmpty(palabra)) {
            return "Seña";
        }

        return palabra;
    }
}