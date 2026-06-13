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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_abecedario_menu);

        inicializarVistas();
        configurarClicks();
    }

    private void inicializarVistas() {
        btnRegresar = findViewById(R.id.btnRegresar);

        // En algunos layouts el ID del diccionario se llama navDiccionario
        navDiccionario = findViewById(R.id.navDiccionario);

        // En el menú principal vi que también usabas este ID
        navAbecedarioMenuActivity = findViewById(R.id.navAbecedarioMenuActivity);

        navProgreso = findViewById(R.id.navProgreso);
        navPerfil = findViewById(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        // Ya estamos en Diccionario/Abecedario, entonces solo mostramos aviso suave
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
            navProgreso.setOnClickListener(v ->
                    abrirPantalla("com.example.sena.Progreso")
            );
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v ->
                    abrirPantalla("com.example.sena.Perfil")
            );
        }
    }

    private void abrirPantalla(String nombreClase) {
        try {
            Class<?> clase = Class.forName(nombreClase);
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (ClassNotFoundException e) {
            Toast.makeText(this, "Pantalla no encontrada", Toast.LENGTH_SHORT).show();
        }
    }
}