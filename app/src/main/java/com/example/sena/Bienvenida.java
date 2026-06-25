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

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sesionManager = new SesionManager(this);

        if (sesionManager.haySesion()) {
            abrirInicioLimpiandoPila();
            return;
        }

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
        try {
            Intent intent = new Intent(this, InicioSesion.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir inicio de sesión", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirRegistro() {
        try {
            Intent intent = new Intent(this, Registro.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir registro", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirInicioLimpiandoPila() {
        Intent intent = new Intent(this, Inicio.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}