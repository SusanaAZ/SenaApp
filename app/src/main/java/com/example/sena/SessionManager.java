package com.example.sena;

import android.content.Context;

public class SessionManager {

    public static void setLoggedUser(Context ctx, String username) {
        AdminSesiones.setLoggedUser(ctx, username);
    }

    public static String getLoggedUser(Context ctx) {
        return AdminSesiones.getLoggedUser(ctx);
    }

    public static boolean isLoggedIn(Context ctx) {
        return AdminSesiones.isLoggedIn(ctx);
    }

    public static void logout(Context ctx) {
        AdminSesiones.logout(ctx);
    }

    public static String userPrefix(Context ctx) {
        return AdminSesiones.userPrefix(ctx);
    }

    public static void limpiarSesion(Context ctx) {
        AdminSesiones.limpiarSesion(ctx);
    }
}