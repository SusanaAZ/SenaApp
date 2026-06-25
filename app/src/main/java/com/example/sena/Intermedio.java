package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Intermedio extends BaseActivity {

    private View itemOficiosProfesiones;
    private View itemAdjetivos;
    private View itemPreguntas;
    private View itemNegaciones;
    private View itemFrasesCotidianas;
    private View itemTransporte;
    private View itemLugares;

    private View btnRegresar;
    private View navDiccionario;
    private View navProgreso;
    private View navPerfil;

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sesionManager = new SesionManager(this);

        if (!validarAccesoPremium()) {
            return;
        }

        setContentView(R.layout.activity_intermedio);
        setupGlobalChatButton();

        inicializarVistas();
        configurarClicks();
    }

    private boolean validarAccesoPremium() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para acceder a Intermedio", Toast.LENGTH_SHORT).show();
            abrirLogin();
            finish();
            return false;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Intermedio forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, PremiumActivity.class));
            finish();
            return false;
        }

        return true;
    }

    private void inicializarVistas() {
        itemOficiosProfesiones = findViewByIdSeguro(R.id.itemOficiosProfesiones);
        itemAdjetivos = findViewByIdSeguro(R.id.itemAdjetivos);
        itemPreguntas = findViewByIdSeguro(R.id.itemPreguntas);
        itemNegaciones = findViewByIdSeguro(R.id.itemNegaciones);
        itemFrasesCotidianas = findViewByIdSeguro(R.id.itemFrasesCotidianas);
        itemTransporte = findViewByIdSeguro(R.id.itemTransporte);
        itemLugares = findViewByIdSeguro(R.id.itemLugares);

        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);
        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (itemOficiosProfesiones != null) {
            itemOficiosProfesiones.setOnClickListener(v ->
                    abrirCategoria(ModuleStructure.INT_OFICIOS, "Oficios y Profesiones")
            );
        }

        if (itemAdjetivos != null) {
            itemAdjetivos.setOnClickListener(v ->
                    abrirCategoria(ModuleStructure.INT_ADJETIVOS, "Adjetivos")
            );
        }

        if (itemPreguntas != null) {
            itemPreguntas.setOnClickListener(v ->
                    abrirCategoria(ModuleStructure.INT_PREGUNTAS, "Preguntas")
            );
        }

        if (itemNegaciones != null) {
            itemNegaciones.setOnClickListener(v ->
                    abrirCategoria(ModuleStructure.INT_NEG_AFIR, "Negaciones y Afirmaciones")
            );
        }

        if (itemFrasesCotidianas != null) {
            itemFrasesCotidianas.setOnClickListener(v ->
                    abrirCategoria(ModuleStructure.INT_FRASES, "Frases Cotidianas")
            );
        }

        if (itemTransporte != null) {
            itemTransporte.setOnClickListener(v ->
                    abrirCategoria(ModuleStructure.INT_TRANS_DIR, "Transporte y Direcciones")
            );
        }

        if (itemLugares != null) {
            itemLugares.setOnClickListener(v ->
                    abrirCategoria(ModuleStructure.INT_LUGARES, "Lugares")
            );
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v -> abrirActividad(AbecedarioMenuActivity.class));
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v -> abrirPantallaPrivada(Progreso.class));
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v -> abrirPantallaPrivada(Perfil.class));
        }
    }

    private void abrirCategoria(String sectionId, String titulo) {
        Intent intent = new Intent(this, CategoriaListaActivity.class);

        intent.putExtra("MODE", CategoriaListaActivity.MODE_ITEMS);
        intent.putExtra("MODULE_KEY", ModuleStructure.INTERMEDIO);
        intent.putExtra("SECTION_ID", sectionId);
        intent.putExtra("SECTION_TITLE", titulo);

        intent.putExtra("CATEGORY_KEY", sectionId);
        intent.putExtra("TITLE", titulo);

        startActivity(intent);
    }

    private void abrirPantallaPrivada(Class<?> clase) {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para continuar", Toast.LENGTH_SHORT).show();
            abrirLogin();
            return;
        }

        abrirActividad(clase);
    }

    private void abrirActividad(Class<?> clase) {
        try {
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirLogin() {
        abrirActividad(InicioSesion.class);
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