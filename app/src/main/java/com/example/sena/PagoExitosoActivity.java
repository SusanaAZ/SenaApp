package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class PagoExitosoActivity extends AppCompatActivity {

    private Button btnIrAlContenido;
    private Button btnVolverInicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago_exitoso);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnIrAlContenido = findViewById(R.id.btnIrAlContenido);
        btnVolverInicio = findViewById(R.id.btnVolverInicio);
    }

    private void configurarEventos() {
        btnIrAlContenido.setOnClickListener(v -> {
            Intent intent = new Intent(this, Avanzado.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });

        btnVolverInicio.setOnClickListener(v -> {
            Intent intent = new Intent(this, Inicio.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}