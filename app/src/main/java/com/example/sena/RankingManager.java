package com.example.sena;

import android.content.Context;
import android.text.TextUtils;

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

        SesionManager sesionManager = new SesionManager(context);

        if (!sesionManager.haySesion()) {
            return lista;
        }

        String usuarioActual = sesionManager.getUsername();
        String nombre = sesionManager.getNombre();

        if (TextUtils.isEmpty(usuarioActual)) {
            usuarioActual = sesionManager.getCorreo();
        }

        if (TextUtils.isEmpty(usuarioActual)) {
            usuarioActual = "usuario";
        }

        if (TextUtils.isEmpty(nombre)) {
            nombre = usuarioActual;
        }

        /*
         * Estos datos siguen como respaldo local.
         * La versión buena del ranking debe venir del backend.
         */
        int puntos = Administracion.getPuntos(context, usuarioActual);
        int nivel = Administracion.getNivel(context, usuarioActual);
        int racha = Administracion.getRacha(context, usuarioActual);
        int avatar = Administracion.getAvatar(context, usuarioActual);

        lista.add(new RankingItem(
                1,
                usuarioActual,
                nombre,
                puntos,
                nivel,
                racha,
                avatar
        ));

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
        if (context == null) return -1;

        SesionManager sesionManager = new SesionManager(context);

        String user = sesionManager.getUsername();

        if (TextUtils.isEmpty(user)) {
            user = sesionManager.getCorreo();
        }

        if (TextUtils.isEmpty(user)) {
            return -1;
        }

        List<RankingItem> ranking = obtenerRankingLocal(context);

        for (RankingItem item : ranking) {
            if (user.equalsIgnoreCase(item.getUsuario())) {
                return item.getPosicion();
            }
        }

        return -1;
    }
}