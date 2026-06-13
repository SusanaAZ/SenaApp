package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Avanzado extends AppCompatActivity {

    private View itemPreposiciones;
    private View itemConectoresTemporales;
    private View itemAdverbios;
    private View itemComparacionesConectores;
    private View itemMedioAmbiente;
    private View itemNoticiasEventos;

    private View btnRegresar;
    private View navDiccionario;
    private View navProgreso;
    private View navPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_avanzado);

        inicializarVistas();
        configurarClicks();
    }

    private void inicializarVistas() {
        itemPreposiciones = findViewById(R.id.itemPreposiciones);
        itemConectoresTemporales = findViewById(R.id.itemConectoresTemporales);
        itemAdverbios = findViewById(R.id.itemAdverbios);
        itemComparacionesConectores = findViewById(R.id.itemComparacionesConectores);
        itemMedioAmbiente = findViewById(R.id.itemMedioAmbiente);
        itemNoticiasEventos = findViewById(R.id.itemNoticiasEventos);

        btnRegresar = findViewById(R.id.btnRegresar);
        navDiccionario = findViewById(R.id.navDiccionario);
        navProgreso = findViewById(R.id.navProgreso);
        navPerfil = findViewById(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (itemPreposiciones != null) {
            itemPreposiciones.setOnClickListener(v ->
                    abrirCategoriaPremium("AV_PREPOS", "Preposiciones")
            );
        }

        if (itemConectoresTemporales != null) {
            itemConectoresTemporales.setOnClickListener(v ->
                    abrirCategoriaPremium("AV_CON_TEMP", "Conectores Temporales")
            );
        }

        if (itemAdverbios != null) {
            itemAdverbios.setOnClickListener(v ->
                    abrirCategoriaPremium("AV_ADVERBIOS", "Adverbios")
            );
        }

        if (itemComparacionesConectores != null) {
            itemComparacionesConectores.setOnClickListener(v ->
                    abrirCategoriaPremium("AV_COMP_CON", "Comparaciones y Conectores")
            );
        }

        if (itemMedioAmbiente != null) {
            itemMedioAmbiente.setOnClickListener(v ->
                    abrirCategoriaPremium("AV_AMBIENTE", "Medio Ambiente")
            );
        }

        if (itemNoticiasEventos != null) {
            itemNoticiasEventos.setOnClickListener(v ->
                    abrirCategoriaPremium("AV_NOTICIAS", "Noticias y Eventos")
            );
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v ->
                    startActivity(new Intent(this, AbecedarioMenuActivity.class))
            );
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v ->
                    startActivity(new Intent(this, Progreso.class))
            );
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v ->
                    startActivity(new Intent(this, Perfil.class))
            );
        }
    }

    private void abrirCategoriaPremium(String categoryKey, String titulo) {
        if (!AdminSesiones.isLoggedIn(this)) {
            Toast.makeText(this, "Inicia sesión para acceder a esta sección", Toast.LENGTH_SHORT).show();
            abrirLogin();
            return;
        }

        if (!PremiumManager.esPremium(this)) {
            Intent intent = new Intent(this, PremiumActivity.class);
            startActivity(intent);
            return;
        }

        abrirCategoria(categoryKey, titulo);
    }

    private void abrirCategoria(String categoryKey, String titulo) {
        Intent intent = new Intent(this, CategoriaListaActivity.class);

        intent.putExtra("MODE", CategoriaListaActivity.MODE_SECTIONS);
        intent.putExtra("MODULE_KEY", ModuleStructure.AVANZADO);
        intent.putExtra("CATEGORY_KEY", categoryKey);
        intent.putExtra("TITLE", titulo);

        startActivity(intent);
    }

    private void abrirLogin() {
        Intent intent = new Intent(this, InicioSesion.class);
        startActivity(intent);
    }
}