package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TerminosActivity extends AppCompatActivity {

    private static final String PREF = "SENA_TERMINOS";
    private static final String KEY_ACEPTADOS_INVITADO = "terminos_aceptados_invitado";

    private Button btnAceptarTerminos;
    private Button btnRegresarTerminos;

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terminos);

        sesionManager = new SesionManager(this);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnAceptarTerminos = findViewById(R.id.btnAceptarTerminos);
        btnRegresarTerminos = findViewById(R.id.btnRegresarTerminos);
    }

    private void configurarEventos() {
        if (btnAceptarTerminos != null) {
            btnAceptarTerminos.setOnClickListener(v -> aceptarTerminos());
        }

        if (btnRegresarTerminos != null) {
            btnRegresarTerminos.setOnClickListener(v -> finish());
        }
    }

    private void aceptarTerminos() {
        SharedPreferences sp = getSharedPreferences(PREF, Context.MODE_PRIVATE);

        sp.edit()
                .putBoolean(obtenerKeyTerminos(this), true)
                .apply();

        Toast.makeText(this, "Términos aceptados", Toast.LENGTH_SHORT).show();
        finish();
    }

    public static boolean terminosAceptados(Context context) {
        if (context == null) return false;

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getBoolean(obtenerKeyTerminos(context), false);
    }

    public static void resetTerminos(Context context) {
        if (context == null) return;

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit().remove(obtenerKeyTerminos(context)).apply();
    }

    private static String obtenerKeyTerminos(Context context) {
        if (context == null) {
            return KEY_ACEPTADOS_INVITADO;
        }

        SesionManager sesionManager = new SesionManager(context);

        String username = sesionManager.getUsername();
        if (!TextUtils.isEmpty(username)) {
            return "terminos_aceptados_" + username.trim().toLowerCase();
        }

        String correo = sesionManager.getCorreo();
        if (!TextUtils.isEmpty(correo)) {
            return "terminos_aceptados_" + correo.trim().toLowerCase();
        }

        return KEY_ACEPTADOS_INVITADO;
    }
}