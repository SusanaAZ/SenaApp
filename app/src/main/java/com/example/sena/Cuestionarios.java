package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Cuestionarios extends AppCompatActivity {

    private View btnFacil;
    private View btnIntermedio;
    private View btnDificil;
    private View btnRegresar;

    private View navDiccionario;
    private View navProgreso;
    private View navPerfil;

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cuestionarios);

        sesionManager = new SesionManager(this);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnFacil = findViewById(R.id.btnCuestionarioFacil);
        btnIntermedio = findViewById(R.id.btnCuestionarioIntermedio);
        btnDificil = findViewById(R.id.btnCuestionarioDificil);
        btnRegresar = findViewById(R.id.btnRegresar);

        navDiccionario = findViewById(R.id.navDiccionario);
        navProgreso = findViewById(R.id.navProgreso);
        navPerfil = findViewById(R.id.navPerfil);
    }

    private void configurarEventos() {
        if (btnFacil != null) {
            btnFacil.setOnClickListener(v -> abrirActividad(CuestionarioFacil.class));
        }

        if (btnIntermedio != null) {
            btnIntermedio.setOnClickListener(v ->
                    abrirActividadPremium(CuestionarioIntermedio.class, "Cuestionario Intermedio")
            );
        }

        if (btnDificil != null) {
            btnDificil.setOnClickListener(v ->
                    abrirActividadPremium(CuestionarioDificil.class, "Cuestionario Difícil")
            );
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> regresarInicio());
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v -> abrirActividad(AbecedarioMenuActivity.class));
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v -> abrirActividad(Progreso.class));
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v -> abrirActividad(Perfil.class));
        }
    }

    private void abrirActividad(Class<?> activityDestino) {
        try {
            Intent intent = new Intent(this, activityDestino);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirActividadPremium(Class<?> activityDestino, String nombreSeccion) {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para acceder a " + nombreSeccion, Toast.LENGTH_SHORT).show();
            abrirActividad(InicioSesion.class);
            return;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, nombreSeccion + " es Premium", Toast.LENGTH_SHORT).show();
            abrirActividad(PremiumActivity.class);
            return;
        }

        abrirActividad(activityDestino);
    }

    private void regresarInicio() {
        Intent intent = new Intent(this, Inicio.class);
        startActivity(intent);
        finish();
    }
}