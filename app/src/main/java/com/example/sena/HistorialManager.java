package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class HistorialManager {

    private static final String PREF = "SENA_HISTORIAL";

    private static String normalizarUsuario(String user) {
        if (user == null) return "";
        return user.trim().toLowerCase();
    }

    private static String prefijoUsuario(Context ctx) {
        if (ctx == null) {
            return "guest_";
        }

        SesionManager sesionManager = new SesionManager(ctx);

        String user = sesionManager.getUsername();

        if (TextUtils.isEmpty(user)) {
            user = sesionManager.getCorreo();
        }

        if (TextUtils.isEmpty(user)) {
            return "guest_";
        }

        return "u_" + normalizarUsuario(user) + "_";
    }

    private static String crearKey(Context ctx) {
        return prefijoUsuario(ctx) + "actividad_" + System.currentTimeMillis();
    }

    public static void registrarActividad(Context ctx, String tipo, String titulo, String descripcion, int puntos) {
        if (ctx == null) return;

        tipo = limpiar(tipo);
        titulo = limpiar(titulo);
        descripcion = limpiar(descripcion);

        if (TextUtils.isEmpty(tipo)) tipo = "Actividad";
        if (TextUtils.isEmpty(titulo)) titulo = "Actividad completada";
        if (TextUtils.isEmpty(descripcion)) descripcion = "Actividad realizada en SENA.";

        String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());

        String data = tipo + "||" + titulo + "||" + descripcion + "||" + puntos + "||" + fecha;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit().putString(crearKey(ctx), data).apply();
    }

    public static List<HistorialItem> obtenerHistorial(Context ctx) {
        List<HistorialItem> lista = new ArrayList<>();

        if (ctx == null) return lista;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        String prefijo = prefijoUsuario(ctx);

        Map<String, ?> all = sp.getAll();

        for (String key : all.keySet()) {
            if (!key.startsWith(prefijo)) continue;

            Object value = all.get(key);

            if (!(value instanceof String)) continue;

            HistorialItem item = parsear((String) value);

            if (item != null) {
                lista.add(0, item);
            }
        }

        return lista;
    }

    public static void limpiarHistorial(Context ctx) {
        if (ctx == null) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();

        String prefijo = prefijoUsuario(ctx);

        for (String key : sp.getAll().keySet()) {
            if (key.startsWith(prefijo)) {
                editor.remove(key);
            }
        }

        editor.apply();
    }

    private static HistorialItem parsear(String data) {
        if (TextUtils.isEmpty(data)) return null;

        String[] partes = data.split("\\|\\|");

        if (partes.length < 5) return null;

        int puntos = 0;

        try {
            puntos = Integer.parseInt(partes[3]);
        } catch (Exception ignored) {
        }

        return new HistorialItem(
                partes[0],
                partes[1],
                partes[2],
                puntos,
                partes[4]
        );
    }

    private static String limpiar(String value) {
        if (value == null) return "";
        return value.trim();
    }

    public static class HistorialItem {
        private final String tipo;
        private final String titulo;
        private final String descripcion;
        private final int puntos;
        private final String fecha;

        public HistorialItem(String tipo, String titulo, String descripcion, int puntos, String fecha) {
            this.tipo = tipo;
            this.titulo = titulo;
            this.descripcion = descripcion;
            this.puntos = puntos;
            this.fecha = fecha;
        }

        public String getTipo() {
            return tipo;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public int getPuntos() {
            return puntos;
        }

        public String getFecha() {
            return fecha;
        }
    }
}