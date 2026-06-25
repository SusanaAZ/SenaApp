package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

public class PremiumManager {

    private static final String PREF = "SENA_PREMIUM";

    private static String normalizarUsuario(String user) {
        if (user == null) return "";
        return user.trim().toLowerCase();
    }

    private static String keyPremium(String user) {
        return "premium_" + normalizarUsuario(user);
    }

    private static String keyFechaPremium(String user) {
        return "premium_fecha_" + normalizarUsuario(user);
    }

    private static String obtenerUsuarioActual(Context context) {
        if (context == null) return "";

        SesionManager sesionManager = new SesionManager(context);

        String username = sesionManager.getUsername();

        if (!TextUtils.isEmpty(username)) {
            return username;
        }

        String correo = sesionManager.getCorreo();

        if (!TextUtils.isEmpty(correo)) {
            return correo;
        }

        String nombre = sesionManager.getNombre();

        if (!TextUtils.isEmpty(nombre)) {
            return nombre;
        }

        return "";
    }

    public static boolean esPremium(Context context) {
        if (context == null) return false;

        SesionManager sesionManager = new SesionManager(context);

        if (!sesionManager.haySesion()) {
            return false;
        }

        String user = obtenerUsuarioActual(context);

        if (TextUtils.isEmpty(user)) {
            return false;
        }

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getBoolean(keyPremium(user), false);
    }

    public static void activarPremium(Context context) {
        if (context == null) return;

        SesionManager sesionManager = new SesionManager(context);

        if (!sesionManager.haySesion()) {
            return;
        }

        String user = obtenerUsuarioActual(context);

        if (TextUtils.isEmpty(user)) {
            return;
        }

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        sp.edit()
                .putBoolean(keyPremium(user), true)
                .putLong(keyFechaPremium(user), System.currentTimeMillis())
                .apply();

        HistorialManager.registrarActividad(
                context,
                "Premium",
                "SENA Premium activado",
                "Se activó el acceso Premium para desbloquear contenido avanzado.",
                0
        );
    }

    public static void desactivarPremium(Context context) {
        if (context == null) return;

        String user = obtenerUsuarioActual(context);

        if (TextUtils.isEmpty(user)) {
            return;
        }

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        sp.edit()
                .putBoolean(keyPremium(user), false)
                .remove(keyFechaPremium(user))
                .apply();
    }

    public static long getFechaActivacionPremium(Context context) {
        if (context == null) return 0L;

        String user = obtenerUsuarioActual(context);

        if (TextUtils.isEmpty(user)) {
            return 0L;
        }

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getLong(keyFechaPremium(user), 0L);
    }

    public static String getTextoEstadoPremium(Context context) {
        if (esPremium(context)) {
            return "Cuenta Premium";
        }

        return "Cuenta Gratis";
    }
}