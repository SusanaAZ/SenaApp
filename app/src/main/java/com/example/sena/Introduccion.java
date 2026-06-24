package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Introduccion extends BaseActivity {

    private View itemAbecedario;
    private View itemColores;
    private View itemNumeros;
    private View itemAlimentos;
    private View itemAnimales;
    private View itemCuerpo;
    private View itemVestimenta;

    private View btnRegresar;
    private View navDiccionario;
    private View navProgreso;
    private View navPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_introduccion);
        setupGlobalChatButton();

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        /*
         * Estos IDs vienen heredados del layout original.
         * Aunque los nombres digan Familia/Pronombres/etc.,
         * aquí representan Abecedario/Colores/Números/etc.
         */
        itemAbecedario = findViewByIdSeguro(R.id.itemFamilia);
        itemColores = findViewByIdSeguro(R.id.itemPronombres);
        itemNumeros = findViewByIdSeguro(R.id.itemTiempo);
        itemAlimentos = findViewByIdSeguro(R.id.itemSaludos);
        itemAnimales = findViewByIdSeguro(R.id.itemPalabrasBasicas);
        itemCuerpo = findViewByIdSeguro(R.id.itemVerbos);
        itemVestimenta = findViewByIdSeguro(R.id.itemEmociones);

        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);

        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarEventos() {
        if (itemAbecedario != null) {
            itemAbecedario.setOnClickListener(v ->
                    abrirActividad(AbecedarioMenuActivity.class)
            );
        }

        if (itemColores != null) {
            itemColores.setOnClickListener(v ->
                    abrirActividad(Colores.class)
            );
        }

        if (itemNumeros != null) {
            itemNumeros.setOnClickListener(v ->
                    abrirActividad(Numeros.class)
            );
        }

        if (itemAlimentos != null) {
            itemAlimentos.setOnClickListener(v ->
                    abrirActividad(Alimentos.class)
            );
        }

        if (itemAnimales != null) {
            itemAnimales.setOnClickListener(v ->
                    abrirActividad(Animales.class)
            );
        }

        if (itemCuerpo != null) {
            itemCuerpo.setOnClickListener(v ->
                    abrirActividad(Cuerpo.class)
            );
        }

        if (itemVestimenta != null) {
            itemVestimenta.setOnClickListener(v ->
                    abrirActividad(Vestimenta.class)
            );
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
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

    private void abrirActividad(Class<?> clase) {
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