package com.example.sena;

import android.text.TextUtils;

public class ContenidoItem {

    private final String id;
    private final String titulo;
    private final String descripcion;
    private final String imageResName;

    public ContenidoItem(String id, String titulo, String descripcion, String imageResName) {
        this.id = limpiar(id);
        this.titulo = limpiar(titulo);
        this.descripcion = limpiar(descripcion);
        this.imageResName = limpiar(imageResName);
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImageResName() {
        return imageResName;
    }

    public boolean tieneImagen() {
        return !TextUtils.isEmpty(imageResName);
    }

    private String limpiar(String valor) {
        if (valor == null) {
            return "";
        }

        return valor.trim();
    }

    @Override
    public String toString() {
        if (TextUtils.isEmpty(titulo)) {
            return "Contenido";
        }

        return titulo;
    }
}