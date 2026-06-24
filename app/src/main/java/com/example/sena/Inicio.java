package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Inicio extends BaseActivity {

    private View btnIntroduccion;
    private View btnBasico;
    private View btnIntermedio;
    private View btnAvanzado;
    private View btnJuegos;
    private View btnCuestionarios;

    private View navAbecedarioMenuActivity;
    private View navProgreso;
    private View navPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!AdminSesiones.isLoggedIn(this)) {
            abrirLoginLimpiandoPila();
            return;
        }

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);
        setupGlobalChatButton();

        AdminSesiones.guardarUltimaPantalla(this, "Inicio");

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnIntroduccion = findViewByIdSeguro(R.id.btnIntroduccion);
        btnBasico = findViewByIdSeguro(R.id.btnBasico);
        btnIntermedio = findViewByIdSeguro(R.id.btnIntermedio);
        btnAvanzado = findViewByIdSeguro(R.id.btnAvanzado);
        btnJuegos = findViewByIdSeguro(R.id.btnJuegos);
        btnCuestionarios = findViewByIdSeguro(R.id.btnCuestionarios);

        navAbecedarioMenuActivity = findViewByIdSeguro(R.id.navAbecedarioMenuActivity);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarEventos() {
        if (btnIntroduccion != null) {
            btnIntroduccion.setOnClickListener(v ->
                    abrirActividad(Introduccion.class)
            );
        }

        if (btnBasico != null) {
            btnBasico.setOnClickListener(v -> abrirBasico());
        }

        if (btnIntermedio != null) {
            btnIntermedio.setOnClickListener(v -> abrirIntermedio());
        }

        if (btnAvanzado != null) {
            btnAvanzado.setOnClickListener(v -> abrirAvanzado());
        }

        if (btnJuegos != null) {
            btnJuegos.setOnClickListener(v ->
                    abrirActividad(Juegos.class)
            );
        }

        if (btnCuestionarios != null) {
            btnCuestionarios.setOnClickListener(v ->
                    abrirActividad(Cuestionarios.class)
            );
        }

        if (navAbecedarioMenuActivity != null) {
            navAbecedarioMenuActivity.setOnClickListener(v ->
                    abrirActividad(AbecedarioMenuActivity.class)
            );
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v ->
                    abrirActividad(Progreso.class)
            );
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v ->
                    abrirActividad(Perfil.class)
            );
        }
    }

    private void abrirBasico() {
        /*
         * Básico es gratis, pero respeta el avance de Introducción.
         * Si después quieres permitir Básico sin completar Introducción, quitamos este bloque.
         */
        if (!ModuleProgressManager.isModuleCompleted(this, ModuleStructure.INTRO)) {
            int seen = ModuleProgressManager.getSeenCount(this, ModuleStructure.INTRO);
            int total = ModuleStructure.getTotalItemsForModule(ModuleStructure.INTRO);

            Toast.makeText(
                    this,
                    "Primero completa Introducción (" + seen + "/" + total + ")",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        abrirActividad(Basico.class);
    }

    private void abrirIntermedio() {
        /*
         * Intermedio será Premium.
         * También revisa avance de Básico para mantener flujo tipo niveles.
         */
        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Intermedio forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            abrirActividad(PremiumActivity.class);
            return;
        }

        if (!ModuleProgressManager.isModuleCompleted(this, ModuleStructure.BASICO)) {
            int seen = ModuleProgressManager.getSeenCount(this, ModuleStructure.BASICO);
            int total = ModuleStructure.getTotalItemsForModule(ModuleStructure.BASICO);

            Toast.makeText(
                    this,
                    "Primero completa Básico (" + seen + "/" + total + ")",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        abrirActividad(Intermedio.class);
    }

    private void abrirAvanzado() {
        /*
         * Avanzado será Premium.
         * También revisa avance de Intermedio.
         */
        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Avanzado forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            abrirActividad(PremiumActivity.class);
            return;
        }

        if (!ModuleProgressManager.isModuleCompleted(this, ModuleStructure.INTERMEDIO)) {
            int seen = ModuleProgressManager.getSeenCount(this, ModuleStructure.INTERMEDIO);
            int total = ModuleStructure.getTotalItemsForModule(ModuleStructure.INTERMEDIO);

            Toast.makeText(
                    this,
                    "Primero completa Intermedio (" + seen + "/" + total + ")",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        abrirActividad(Avanzado.class);
    }

    private void abrirActividad(Class<?> clase) {
        try {
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirLoginLimpiandoPila() {
        boolean abierto = abrirPrimeraPantallaDisponibleLimpiandoPila(
                "com.example.sena.InicioSesion",
                "com.example.sena.Login",
                "com.example.sena.IniciarSesion",
                "com.example.sena.LoginActivity",
                "com.example.sena.Bienvenida"
        );

        if (!abierto) {
            Toast.makeText(this, "No se encontró pantalla de inicio de sesión", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private boolean abrirPrimeraPantallaDisponibleLimpiandoPila(String... nombresClases) {
        for (String nombreClase : nombresClases) {
            try {
                Class<?> clase = Class.forName(nombreClase);
                Intent intent = new Intent(this, clase);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                return true;
            } catch (ClassNotFoundException ignored) {
                // Probamos con el siguiente nombre.
            } catch (Exception e) {
                return false;
            }
        }

        return false;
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