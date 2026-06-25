package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PagoExitosoActivity extends AppCompatActivity {

    private Button btnIrAlContenido;
    private Button btnVolverInicio;

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago_exitoso);

        sesionManager = new SesionManager(this);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnIrAlContenido = findViewById(R.id.btnIrAlContenido);
        btnVolverInicio = findViewById(R.id.btnVolverInicio);
    }

    private void configurarEventos() {
        if (btnIrAlContenido != null) {
            btnIrAlContenido.setOnClickListener(v -> irAContenidoPremium());
        }

        if (btnVolverInicio != null) {
            btnVolverInicio.setOnClickListener(v -> volverInicio());
        }
    }

    private void irAContenidoPremium() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para acceder a Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, InicioSesion.class));
            finish();
            return;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Primero activa Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, PremiumActivity.class));
            finish();
            return;
        }

        Intent intent = new Intent(this, Avanzado.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    private void volverInicio() {
        Intent intent = new Intent(this, Inicio.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}