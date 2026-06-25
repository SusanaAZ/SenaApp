package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Patterns;

public class Administracion {

    private static final String PREF = "SENA_AUTH";

    private static String normalizarUsuario(String user) {
        if (user == null) return "";
        return user.trim().toLowerCase();
    }

    private static String keyPass(String user) {
        return "user_" + normalizarUsuario(user) + "_pass";
    }

    private static String keyEmail(String user) {
        return "user_" + normalizarUsuario(user) + "_email";
    }

    private static String keyNombre(String user) {
        return "user_" + normalizarUsuario(user) + "_nombre";
    }

    private static String keyAvatar(String user) {
        return "user_" + normalizarUsuario(user) + "_avatar";
    }

    private static String keyPremium(String user) {
        return "user_" + normalizarUsuario(user) + "_premium";
    }

    private static String keyPuntos(String user) {
        return "user_" + normalizarUsuario(user) + "_puntos";
    }

    private static String keyNivel(String user) {
        return "user_" + normalizarUsuario(user) + "_nivel";
    }

    private static String keyRacha(String user) {
        return "user_" + normalizarUsuario(user) + "_racha";
    }

    private static String keyLeccionesHoy(String user) {
        return "user_" + normalizarUsuario(user) + "_lecciones_hoy";
    }

    private static String keyLeccionesCompletadas(String user) {
        return "user_" + normalizarUsuario(user) + "_lecciones_completadas";
    }

    private static String keyFechaUltimaPractica(String user) {
        return "user_" + normalizarUsuario(user) + "_fecha_ultima_practica";
    }

    private static String obtenerUsuarioSesion(Context ctx) {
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

        String nombre = sesionManager.getNombre();
        if (!TextUtils.isEmpty(nombre)) {
            return normalizarUsuario(nombre);
        }

        return "";
    }

    private static String resolverUsuario(Context ctx, String user) {
        user = normalizarUsuario(user);

        if (!TextUtils.isEmpty(user)) {
            return user;
        }

        return getLoggedUser(ctx);
    }

    public static boolean userExists(Context ctx, String user) {
        if (ctx == null || TextUtils.isEmpty(user)) return false;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.contains(keyPass(user));
    }

    public static boolean emailValido(String email) {
        return !TextUtils.isEmpty(email)
                && Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches();
    }

    public static boolean passwordValida(String pass) {
        return !TextUtils.isEmpty(pass) && pass.trim().length() >= 6;
    }

    /*
     * Legacy local.
     * La app actual debe iniciar sesión con InicioSesion + backend.
     */
    public static int login(Context ctx, String user, String pass) {
        if (ctx == null) return 3;

        user = normalizarUsuario(user);

        if (TextUtils.isEmpty(user) || TextUtils.isEmpty(pass)) {
            return 3;
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        if (!sp.contains(keyPass(user))) {
            return 1;
        }

        String savedPass = sp.getString(keyPass(user), "");

        if (!pass.equals(savedPass)) {
            return 2;
        }

        AdminSesiones.setLoggedUser(ctx, user);
        return 0;
    }

    /*
     * Legacy local.
     * La app actual debe registrarse con Registro + backend.
     */
    public static int register(Context ctx, String email, String user, String pass) {
        if (ctx == null) return 1;

        user = normalizarUsuario(user);

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(user) || TextUtils.isEmpty(pass)) {
            return 1;
        }

        email = email.trim();

        if (!emailValido(email)) {
            return 3;
        }

        if (!passwordValida(pass)) {
            return 4;
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        if (sp.contains(keyPass(user))) {
            return 2;
        }

        sp.edit()
                .putString(keyEmail(user), email)
                .putString(keyPass(user), pass)
                .putString(keyNombre(user), user)
                .putInt(keyAvatar(user), 0)
                .putBoolean(keyPremium(user), false)
                .putInt(keyPuntos(user), 0)
                .putInt(keyNivel(user), 1)
                .putInt(keyRacha(user), 0)
                .putInt(keyLeccionesHoy(user), 0)
                .putInt(keyLeccionesCompletadas(user), 0)
                .putString(keyFechaUltimaPractica(user), "")
                .apply();

        AdminSesiones.setLoggedUser(ctx, user);
        return 0;
    }

    public static void logout(Context ctx) {
        if (ctx == null) return;

        new SesionManager(ctx).cerrarSesion();
        AdminSesiones.logout(ctx);
    }

    public static String getLoggedUser(Context ctx) {
        return obtenerUsuarioSesion(ctx);
    }

    public static boolean isLoggedIn(Context ctx) {
        if (ctx == null) return false;
        return new SesionManager(ctx).haySesion();
    }

    public static String getEmail(Context ctx, String user) {
        if (ctx == null) return "";

        SesionManager sesionManager = new SesionManager(ctx);

        String correoSesion = sesionManager.getCorreo();
        if (!TextUtils.isEmpty(correoSesion)) {
            return correoSesion;
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getString(keyEmail(user), "");
    }

    public static String getNombre(Context ctx, String user) {
        if (ctx == null) return "";

        SesionManager sesionManager = new SesionManager(ctx);

        String nombreSesion = sesionManager.getNombre();
        if (!TextUtils.isEmpty(nombreSesion)) {
            return nombreSesion;
        }

        String usernameSesion = sesionManager.getUsername();
        if (!TextUtils.isEmpty(usernameSesion)) {
            return usernameSesion;
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getString(keyNombre(user), normalizarUsuario(user));
    }

    public static int getAvatar(Context ctx, String user) {
        if (ctx == null) return 0;

        user = resolverUsuario(ctx, user);

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(keyAvatar(user), 0);
    }

    public static boolean isPremium(Context ctx, String user) {
        if (ctx == null) return false;
        return PremiumManager.esPremium(ctx);
    }

    public static boolean isPremiumLogged(Context ctx) {
        return PremiumManager.esPremium(ctx);
    }

    public static void activarPremium(Context ctx, String user) {
        if (ctx == null) return;

        user = resolverUsuario(ctx, user);
        if (TextUtils.isEmpty(user)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit()
                .putBoolean(keyPremium(user), true)
                .apply();
    }

    public static void desactivarPremium(Context ctx, String user) {
        if (ctx == null) return;

        user = resolverUsuario(ctx, user);
        if (TextUtils.isEmpty(user)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit()
                .putBoolean(keyPremium(user), false)
                .apply();
    }

    public static int getPuntos(Context ctx, String user) {
        if (ctx == null) return 0;

        user = resolverUsuario(ctx, user);

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(keyPuntos(user), 0);
    }

    public static int getNivel(Context ctx, String user) {
        if (ctx == null) return 1;

        user = resolverUsuario(ctx, user);

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(keyNivel(user), 1);
    }

    public static int getRacha(Context ctx, String user) {
        if (ctx == null) return 0;

        user = resolverUsuario(ctx, user);

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(keyRacha(user), 0);
    }

    public static int getLeccionesHoy(Context ctx, String user) {
        if (ctx == null) return 0;

        user = resolverUsuario(ctx, user);

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(keyLeccionesHoy(user), 0);
    }

    public static int getLeccionesCompletadas(Context ctx, String user) {
        if (ctx == null) return 0;

        user = resolverUsuario(ctx, user);

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(keyLeccionesCompletadas(user), 0);
    }

    public static void sumarPuntos(Context ctx, String user, int puntosGanados) {
        if (ctx == null || puntosGanados <= 0) return;

        user = resolverUsuario(ctx, user);
        if (TextUtils.isEmpty(user)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        int puntosActuales = sp.getInt(keyPuntos(user), 0);
        int nuevosPuntos = puntosActuales + puntosGanados;
        int nuevoNivel = calcularNivel(nuevosPuntos);

        sp.edit()
                .putInt(keyPuntos(user), nuevosPuntos)
                .putInt(keyNivel(user), nuevoNivel)
                .apply();
    }

    public static void sumarPuntosLogged(Context ctx, int puntosGanados) {
        String user = getLoggedUser(ctx);

        if (!TextUtils.isEmpty(user)) {
            sumarPuntos(ctx, user, puntosGanados);
        }
    }

    public static int calcularNivel(int puntos) {
        if (puntos < 50) return 1;
        if (puntos < 120) return 2;
        if (puntos < 220) return 3;
        if (puntos < 350) return 4;
        if (puntos < 500) return 5;
        return 6;
    }

    public static int puntosParaSiguienteNivel(int nivel) {
        switch (nivel) {
            case 1:
                return 50;
            case 2:
                return 120;
            case 3:
                return 220;
            case 4:
                return 350;
            case 5:
                return 500;
            default:
                return 500;
        }
    }

    public static void registrarLeccionCompletada(Context ctx, String user) {
        if (ctx == null) return;

        user = resolverUsuario(ctx, user);
        if (TextUtils.isEmpty(user)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        int lecciones = sp.getInt(keyLeccionesCompletadas(user), 0);
        int leccionesHoy = sp.getInt(keyLeccionesHoy(user), 0);

        sp.edit()
                .putInt(keyLeccionesCompletadas(user), lecciones + 1)
                .putInt(keyLeccionesHoy(user), leccionesHoy + 1)
                .apply();
    }

    public static void registrarLeccionCompletadaLogged(Context ctx) {
        String user = getLoggedUser(ctx);

        if (!TextUtils.isEmpty(user)) {
            registrarLeccionCompletada(ctx, user);
        }
    }

    public static void actualizarRacha(Context ctx, String user, int nuevaRacha) {
        if (ctx == null) return;

        user = resolverUsuario(ctx, user);
        if (TextUtils.isEmpty(user)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit()
                .putInt(keyRacha(user), Math.max(0, nuevaRacha))
                .apply();
    }

    /*
     * Perfil local de respaldo.
     * Si conectas editar perfil al backend, este método puede quedar solo para avatar local.
     */
    public static int actualizarPerfil(Context ctx, String userActual, String nombre, String correo, int avatar) {
        if (ctx == null) return 1;

        userActual = resolverUsuario(ctx, userActual);

        if (TextUtils.isEmpty(userActual) || TextUtils.isEmpty(nombre) || TextUtils.isEmpty(correo)) {
            return 1;
        }

        correo = correo.trim();
        nombre = nombre.trim();

        if (!emailValido(correo)) {
            return 2;
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit()
                .putString(keyNombre(userActual), nombre)
                .putString(keyEmail(userActual), correo)
                .putInt(keyAvatar(userActual), avatar)
                .apply();

        return 0;
    }

    /*
     * Legacy local. La pantalla actual de cambio de contraseña ya debe usar backend.
     */
    public static int cambiarPassword(Context ctx, String user, String actual, String nueva, String confirmar) {
        if (ctx == null) return 1;

        user = resolverUsuario(ctx, user);

        if (TextUtils.isEmpty(user)
                || TextUtils.isEmpty(actual)
                || TextUtils.isEmpty(nueva)
                || TextUtils.isEmpty(confirmar)) {
            return 1;
        }

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        String savedPass = sp.getString(keyPass(user), "");

        if (!actual.equals(savedPass)) {
            return 2;
        }

        if (!passwordValida(nueva)) {
            return 3;
        }

        if (!nueva.equals(confirmar)) {
            return 4;
        }

        sp.edit()
                .putString(keyPass(user), nueva)
                .apply();

        return 0;
    }

    public static void eliminarCuenta(Context ctx, String user) {
        if (ctx == null) return;

        user = resolverUsuario(ctx, user);
        if (TextUtils.isEmpty(user)) return;

        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);

        sp.edit()
                .remove(keyEmail(user))
                .remove(keyPass(user))
                .remove(keyNombre(user))
                .remove(keyAvatar(user))
                .remove(keyPremium(user))
                .remove(keyPuntos(user))
                .remove(keyNivel(user))
                .remove(keyRacha(user))
                .remove(keyLeccionesHoy(user))
                .remove(keyLeccionesCompletadas(user))
                .remove(keyFechaUltimaPractica(user))
                .apply();

        String logged = getLoggedUser(ctx);

        if (user.equals(normalizarUsuario(logged))) {
            logout(ctx);
        }
    }
}