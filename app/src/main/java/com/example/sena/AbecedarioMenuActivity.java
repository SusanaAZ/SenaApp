package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AbecedarioMenuActivity extends AppCompatActivity {

    private View btnRegresar;
    private View navDiccionario;
    private View navAbecedarioMenuActivity;
    private View navProgreso;
    private View navPerfil;

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abecedario_menu);

        sesionManager = new SesionManager(this);

        inicializarVistas();
        configurarClicks();
    }

    private void inicializarVistas() {
        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);

        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navAbecedarioMenuActivity = findViewByIdSeguro(R.id.navAbecedarioMenuActivity);

        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v ->
                    Toast.makeText(this, "Ya estás en Diccionario", Toast.LENGTH_SHORT).show()
            );
        }

        if (navAbecedarioMenuActivity != null) {
            navAbecedarioMenuActivity.setOnClickListener(v ->
                    Toast.makeText(this, "Ya estás en Diccionario", Toast.LENGTH_SHORT).show()
            );
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v -> abrirPantallaPrivada(Progreso.class));
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v -> abrirPantallaPrivada(Perfil.class));
        }
    }

    private void abrirPantallaPrivada(Class<?> clase) {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para continuar", Toast.LENGTH_SHORT).show();
            abrirPantalla(InicioSesion.class);
            return;
        }

        abrirPantalla(clase);
    }

    private void abrirPantalla(Class<?> clase) {
        try {
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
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