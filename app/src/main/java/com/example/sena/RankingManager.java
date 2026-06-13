package com.example.sena;

import android.content.Context;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RankingManager {

    public static class RankingItem {
        private final int posicion;
        private final String usuario;
        private final String nombre;
        private final int puntos;
        private final int nivel;
        private final int racha;
        private final int avatar;

        public RankingItem(int posicion, String usuario, String nombre, int puntos, int nivel, int racha, int avatar) {
            this.posicion = posicion;
            this.usuario = usuario;
            this.nombre = nombre;
            this.puntos = puntos;
            this.nivel = nivel;
            this.racha = racha;
            this.avatar = avatar;
        }

        public int getPosicion() {
            return posicion;
        }

        public String getUsuario() {
            return usuario;
        }

        public String getNombre() {
            return nombre;
        }

        public int getPuntos() {
            return puntos;
        }

        public int getNivel() {
            return nivel;
        }

        public int getRacha() {
            return racha;
        }

        public int getAvatar() {
            return avatar;
        }
    }

    public static List<RankingItem> obtenerRankingLocal(Context context) {
        List<RankingItem> lista = new ArrayList<>();

        if (context == null) return lista;

        String usuarioActual = AdminSesiones.getLoggedUser(context);

        if (usuarioActual == null || usuarioActual.trim().isEmpty()) {
            return lista;
        }

        String nombre = Administracion.getNombre(context, usuarioActual);
        int puntos = Administracion.getPuntos(context, usuarioActual);
        int nivel = Administracion.getNivel(context, usuarioActual);
        int racha = Administracion.getRacha(context, usuarioActual);
        int avatar = Administracion.getAvatar(context, usuarioActual);

        lista.add(new RankingItem(
                1,
                usuarioActual,
                nombre == null || nombre.trim().isEmpty() ? usuarioActual : nombre,
                puntos,
                nivel,
                racha,
                avatar
        ));

        /*
         * Ranking local limitado:
         * por ahora solo aparece el usuario actual.
         * Con Spring Boot aquí se cargará el ranking global real.
         */
        Collections.sort(lista, (a, b) -> Integer.compare(b.getPuntos(), a.getPuntos()));

        List<RankingItem> conPosiciones = new ArrayList<>();

        for (int i = 0; i < lista.size(); i++) {
            RankingItem item = lista.get(i);

            conPosiciones.add(new RankingItem(
                    i + 1,
                    item.getUsuario(),
                    item.getNombre(),
                    item.getPuntos(),
                    item.getNivel(),
                    item.getRacha(),
                    item.getAvatar()
            ));
        }

        return conPosiciones;
    }

    public static int obtenerPosicionUsuario(Context context) {
        List<RankingItem> ranking = obtenerRankingLocal(context);
        String user = AdminSesiones.getLoggedUser(context);

        if (user == null) return -1;

        for (RankingItem item : ranking) {
            if (user.equalsIgnoreCase(item.getUsuario())) {
                return item.getPosicion();
            }
        }

        return -1;
    }
}