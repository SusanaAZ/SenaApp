package com.example.sena;

import java.util.ArrayList;

public class Arreglo {

    private final ArrayList<String> actividades;

    public Arreglo() {
        actividades = new ArrayList<>();

        actividades.add("Inicio de sesión");
        actividades.add("Registro");
        actividades.add("Cuestionario completado");
        actividades.add("Juego completado");
        actividades.add("Lección completada");
        actividades.add("Premium activado");
        actividades.add("Perfil actualizado");
    }

    public ArrayList<String> regresa() {
        return new ArrayList<>(actividades);
    }
}