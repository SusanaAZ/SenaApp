package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Bienvenida extends AppCompatActivity {

    private View btnIniciar;
    private View btnRegistrarse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bienvenida);

        aplicarInsetsSeguro();
        inicializarVistas();
        configurarClicks();
    }

    private void aplicarInsetsSeguro() {
        View main = findViewById(R.id.main);

        if (main != null) {
            ViewCompat.setOnApplyWindowInsetsListener(main, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }

    private void inicializarVistas() {
        btnIniciar = findViewById(R.id.btnIniciar);
        btnRegistrarse = findViewById(R.id.btnRegistrarse);
    }

    private void configurarClicks() {
        if (btnIniciar != null) {
            btnIniciar.setOnClickListener(v -> abrirLogin());
        }

        if (btnRegistrarse != null) {
            btnRegistrarse.setOnClickListener(v -> abrirRegistro());
        }
    }

    private void abrirLogin() {
        abrirPrimeraPantallaDisponible(
                "com.example.sena.Login",
                "com.example.sena.IniciarSesion",
                "com.example.sena.InicioSesion",
                "com.example.sena.LoginActivity"
        );
    }

    private void abrirRegistro() {
        abrirPrimeraPantallaDisponible(
                "com.example.sena.Registro",
                "com.example.sena.Registrarse",
                "com.example.sena.RegistroActivity"
        );
    }

    private void abrirPrimeraPantallaDisponible(String... nombresClases) {
        for (String nombreClase : nombresClases) {
            try {
                Class<?> clase = Class.forName(nombreClase);
                Intent intent = new Intent(this, clase);
                startActivity(intent);
                return;
            } catch (ClassNotFoundException ignored) {
                // Probamos con el siguiente nombre.
            }
        }

        Toast.makeText(this, "Pantalla no encontrada", Toast.LENGTH_SHORT).show();
    }
}