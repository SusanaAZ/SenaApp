package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PremiumActivity extends BaseActivity {

    private Button btnActivarPremium;
    private Button btnRegresarPremium;

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_premium);
        setupGlobalChatButton();

        sesionManager = new SesionManager(this);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnActivarPremium = findViewById(R.id.btnActivarPremium);
        btnRegresarPremium = findViewById(R.id.btnRegresarPremium);
    }

    private void configurarEventos() {
        if (btnActivarPremium != null) {
            btnActivarPremium.setOnClickListener(v -> activarPremium());
        }

        if (btnRegresarPremium != null) {
            btnRegresarPremium.setOnClickListener(v -> finish());
        }
    }

    private void activarPremium() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para activar Premium", Toast.LENGTH_SHORT).show();
            irLogin();
            return;
        }

        if (PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Tu cuenta ya es Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, PagoExitosoActivity.class));
            return;
        }

        Intent intent = new Intent(this, PagoSimuladoActivity.class);
        startActivity(intent);
    }

    private void irLogin() {
        Intent intent = new Intent(this, InicioSesion.class);
        startActivity(intent);
    }
}