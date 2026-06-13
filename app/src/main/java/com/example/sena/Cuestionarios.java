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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cuestionarios);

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
            navDiccionario.setOnClickListener(v ->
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

    private void abrirActividad(Class<?> activityDestino) {
        try {
            Intent intent = new Intent(this, activityDestino);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirActividadPremium(Class<?> activityDestino, String nombreSeccion) {
        if (!AdminSesiones.isLoggedIn(this)) {
            Toast.makeText(this, "Inicia sesión para acceder a " + nombreSeccion, Toast.LENGTH_SHORT).show();
            abrirLogin();
            return;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, nombreSeccion + " es Premium", Toast.LENGTH_SHORT).show();
            abrirActividad(PremiumActivity.class);
            return;
        }

        abrirActividad(activityDestino);
    }

    private void abrirLogin() {
        abrirPrimeraPantallaDisponible(
                "com.example.sena.Login",
                "com.example.sena.IniciarSesion",
                "com.example.sena.InicioSesion",
                "com.example.sena.LoginActivity"
        );
    }

    private void regresarInicio() {
        /*
         * Intentamos volver al inicio principal. Si no existe alguna clase,
         * prueba con las demás. Si ninguna existe, simplemente cierra pantalla.
         */
        boolean abierto = abrirPrimeraPantallaDisponible(
                "com.example.sena.Inicio",
                "com.example.sena.MenuActivity",
                "com.example.sena.MainActivity"
        );

        if (abierto) {
            finish();
        } else {
            finish();
        }
    }

    private boolean abrirPrimeraPantallaDisponible(String... nombresClases) {
        for (String nombreClase : nombresClases) {
            try {
                Class<?> clase = Class.forName(nombreClase);
                Intent intent = new Intent(this, clase);
                startActivity(intent);
                return true;
            } catch (ClassNotFoundException ignored) {
                // Probamos con el siguiente nombre.
            } catch (Exception e) {
                Toast.makeText(this, "No se pudo abrir la pantalla", Toast.LENGTH_SHORT).show();
                return false;
            }
        }

        return false;
    }
}