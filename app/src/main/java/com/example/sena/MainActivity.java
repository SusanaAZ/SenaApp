package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private MaterialButton btnIniciar;
    private MaterialButton btnRegistrarse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        /*
         * Si ya hay sesión iniciada, mandamos directo al Inicio.
         * Así el usuario no tiene que iniciar sesión cada vez que abre la app.
         */
        if (AdminSesiones.isLoggedIn(this)) {
            irAInicio();
            return;
        }

        setContentView(R.layout.activity_main);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnIniciar = findViewByIdSeguro(R.id.btnIniciar);
        btnRegistrarse = findViewByIdSeguro(R.id.btnRegistrarse);
    }

    private void configurarEventos() {
        if (btnIniciar != null) {
            btnIniciar.setOnClickListener(v -> abrirPantalla(InicioSesion.class));
        }

        if (btnRegistrarse != null) {
            btnRegistrarse.setOnClickListener(v -> abrirPantalla(Registro.class));
        }
    }

    private void abrirPantalla(Class<?> clase) {
        try {
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    private void irAInicio() {
        Intent intent = new Intent(this, Inicio.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    @SuppressWarnings("unchecked")
    private <T extends View> T findViewByIdSeguro(int id) {
        try {
            return (T) findViewById(id);
        } catch (Exception e) {
            return null;
        }
    }
}