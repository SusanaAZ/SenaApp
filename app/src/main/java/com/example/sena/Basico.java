package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Basico extends BaseActivity {

    private View itemFamilia;
    private View itemPronombres;
    private View itemTiempo;
    private View itemSaludos;
    private View itemPalabrasBasicas;
    private View itemVerbos;
    private View itemEmociones;

    private View btnRegresar;
    private View navDiccionario;
    private View navProgreso;
    private View navPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basico);
        setupGlobalChatButton();
        inicializarVistas();
        configurarClicks();
    }

    private void inicializarVistas() {
        itemFamilia = findViewById(R.id.itemFamilia);
        itemPronombres = findViewById(R.id.itemPronombres);
        itemTiempo = findViewById(R.id.itemTiempo);
        itemSaludos = findViewById(R.id.itemSaludos);
        itemPalabrasBasicas = findViewById(R.id.itemPalabrasBasicas);
        itemVerbos = findViewById(R.id.itemVerbos);
        itemEmociones = findViewById(R.id.itemEmociones);

        btnRegresar = findViewById(R.id.btnRegresar);
        navDiccionario = findViewById(R.id.navDiccionario);
        navProgreso = findViewById(R.id.navProgreso);
        navPerfil = findViewById(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (itemFamilia != null) {
            itemFamilia.setOnClickListener(v ->
                    abrirCategoria("BAS_FAMILIA", "Familia")
            );
        }

        if (itemPronombres != null) {
            itemPronombres.setOnClickListener(v ->
                    abrirCategoria("BAS_PRONOMBRES", "Pronombres")
            );
        }

        if (itemTiempo != null) {
            itemTiempo.setOnClickListener(v ->
                    abrirCategoria("BAS_TIEMPO", "Semana / Mes / Año")
            );
        }

        if (itemSaludos != null) {
            itemSaludos.setOnClickListener(v ->
                    abrirCategoria("BAS_SALUDOS", "Saludos")
            );
        }

        if (itemPalabrasBasicas != null) {
            itemPalabrasBasicas.setOnClickListener(v ->
                    abrirCategoria("BAS_PALABRAS", "Palabras básicas")
            );
        }

        if (itemVerbos != null) {
            itemVerbos.setOnClickListener(v ->
                    abrirCategoria("BAS_VERBOS", "Verbos")
            );
        }

        if (itemEmociones != null) {
            itemEmociones.setOnClickListener(v ->
                    abrirCategoria("BAS_EMOCIONES", "Emociones y Sentimientos")
            );
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v ->
                    abrirPantalla(AbecedarioMenuActivity.class)
            );
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v ->
                    abrirPantalla(Progreso.class)
            );
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v ->
                    abrirPantalla(Perfil.class)
            );
        }
    }

    private void abrirCategoria(String categoryKey, String titulo) {
        Intent intent = new Intent(this, CategoriaListaActivity.class);

        intent.putExtra("MODE", CategoriaListaActivity.MODE_SECTIONS);
        intent.putExtra("MODULE_KEY", ModuleStructure.BASICO);
        intent.putExtra("CATEGORY_KEY", categoryKey);
        intent.putExtra("TITLE", titulo);

        startActivity(intent);
    }

    private void abrirPantalla(Class<?> clase) {
        try {
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }
}