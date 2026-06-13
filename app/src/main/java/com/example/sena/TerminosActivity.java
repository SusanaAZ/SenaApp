package com.example.sena;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TerminosActivity extends AppCompatActivity {

    private static final String PREF = "SENA_TERMINOS";
    private static final String KEY_ACEPTADOS = "terminos_aceptados";

    private Button btnAceptarTerminos;
    private Button btnRegresarTerminos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_terminos);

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
                .putBoolean(KEY_ACEPTADOS, true)
                .apply();

        Toast.makeText(this, "Términos aceptados", Toast.LENGTH_SHORT).show();
        finish();
    }

    public static boolean terminosAceptados(Context context) {
        if (context == null) return false;

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_ACEPTADOS, false);
    }

    public static void resetTerminos(Context context) {
        if (context == null) return;

        SharedPreferences sp = context.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit().remove(KEY_ACEPTADOS).apply();
    }
}