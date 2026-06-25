package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

public class SesionManager {

    private static final String PREF_NAME = "sena_sesion";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_NOMBRE = "nombre";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_CORREO = "correo";

    private final SharedPreferences prefs;

    public SesionManager(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void guardarSesion(String token, Long userId, String nombre, String username, String correo) {
        prefs.edit()
                .putString(KEY_TOKEN, safe(token))
                .putLong(KEY_USER_ID, userId == null ? -1L : userId)
                .putString(KEY_NOMBRE, safe(nombre))
                .putString(KEY_USERNAME, safe(username))
                .putString(KEY_CORREO, safe(correo))
                .apply();
    }

    public String getToken() {
        return prefs.getString(KEY_TOKEN, "");
    }

    public String getBearerToken() {
        String token = getToken();
        return TextUtils.isEmpty(token) ? null : "Bearer " + token;
    }

    public Long getUserId() {
        return prefs.getLong(KEY_USER_ID, -1L);
    }

    public String getNombre() {
        return prefs.getString(KEY_NOMBRE, "");
    }

    public String getUsername() {
        return prefs.getString(KEY_USERNAME, "");
    }

    public String getCorreo() {
        return prefs.getString(KEY_CORREO, "");
    }

    public boolean haySesion() {
        return !TextUtils.isEmpty(getToken());
    }

    public void cerrarSesion() {
        prefs.edit().clear().apply();
    }

    private String safe(String value) {
        return value == null ? "" : value.trim();
    }
}