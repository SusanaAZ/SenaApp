package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

public class AdminSesiones {

    private static final String PREF = "SENA_SESSION";

    private static final String KEY_USER = "current_user";
    private static final String KEY_IS_LOGGED = "is_logged";
    private static final String KEY_LAST_SCREEN = "last_screen";

    private static String normalizarUsuario(String username) {
        if (username == null) return "";
        return username.trim().toLowerCase();
    }

    public static void setLoggedUser(Context ctx, String username) {
        if (ctx == null) return;

        String user = normalizarUsuario(username);
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        if (TextUtils.isEmpty(user)) {
            sp.edit()
                    .remove(KEY_USER)
                    .putBoolean(KEY_IS_LOGGED, false)
                    .apply();
            return;
        }

        sp.edit()
                .putString(KEY_USER, user)
                .putBoolean(KEY_IS_LOGGED, true)
                .apply();
    }

    public static String getLoggedUser(Context ctx) {
        if (ctx == null) return "";

        SesionManager sesionManager = new SesionManager(ctx);

        String username = sesionManager.getUsername();
        if (!TextUtils.isEmpty(username)) {
            return normalizarUsuario(username);
        }

        String correo = sesionManager.getCorreo();
        if (!TextUtils.isEmpty(correo)) {
            return normalizarUsuario(correo);
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getString(KEY_USER, "");
    }

    public static boolean isLoggedIn(Context ctx) {
        if (ctx == null) return false;

        SesionManager sesionManager = new SesionManager(ctx);

        if (sesionManager.haySesion()) {
            return true;
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        boolean marcadoComoLogueado = sp.getBoolean(KEY_IS_LOGGED, false);
        String user = sp.getString(KEY_USER, "");

        return marcadoComoLogueado && !TextUtils.isEmpty(user);
    }

    public static void logout(Context ctx) {
        if (ctx == null) return;

        SesionManager sesionManager = new SesionManager(ctx);
        sesionManager.cerrarSesion();

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit()
                .remove(KEY_USER)
                .putBoolean(KEY_IS_LOGGED, false)
                .remove(KEY_LAST_SCREEN)
                .apply();
    }

    public static void guardarUltimaPantalla(Context ctx, String nombrePantalla) {
        if (ctx == null || TextUtils.isEmpty(nombrePantalla)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit()
                .putString(KEY_LAST_SCREEN, nombrePantalla)
                .apply();
    }

    public static String getUltimaPantalla(Context ctx) {
        if (ctx == null) return "";

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getString(KEY_LAST_SCREEN, "");
    }

    public static String userPrefix(Context ctx) {
        String user = getLoggedUser(ctx);

        if (TextUtils.isEmpty(user)) {
            return "guest_";
        }

        return "u_" + normalizarUsuario(user) + "_";
    }

    public static void limpiarSesion(Context ctx) {
        logout(ctx);
    }
}