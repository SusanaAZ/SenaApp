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

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_basico);
<<<<<<< HEAD

        sesionManager = new SesionManager(this);

=======
        setupGlobalChatButton();
>>>>>>> 495f3f61330dc4d3f3428bb3373c8aeebdb4c7e4
        inicializarVistas();
        configurarClicks();
    }

    private void inicializarVistas() {
        itemFamilia = findViewByIdSeguro(R.id.itemFamilia);
        itemPronombres = findViewByIdSeguro(R.id.itemPronombres);
        itemTiempo = findViewByIdSeguro(R.id.itemTiempo);
        itemSaludos = findViewByIdSeguro(R.id.itemSaludos);
        itemPalabrasBasicas = findViewByIdSeguro(R.id.itemPalabrasBasicas);
        itemVerbos = findViewByIdSeguro(R.id.itemVerbos);
        itemEmociones = findViewByIdSeguro(R.id.itemEmociones);

        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);
        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (itemFamilia != null) {
            itemFamilia.setOnClickListener(v -> abrirCategoria(ModuleStructure.BAS_FAMILIA, "Familia"));
        }

        if (itemPronombres != null) {
            itemPronombres.setOnClickListener(v -> abrirCategoria(ModuleStructure.BAS_PRONOMBRES, "Pronombres"));
        }

        if (itemTiempo != null) {
            itemTiempo.setOnClickListener(v -> abrirCategoria(ModuleStructure.BAS_TIEMPO, "Semana / Mes / Año"));
        }

        if (itemSaludos != null) {
            itemSaludos.setOnClickListener(v -> abrirCategoria(ModuleStructure.BAS_SALUDOS, "Saludos"));
        }

        if (itemPalabrasBasicas != null) {
            itemPalabrasBasicas.setOnClickListener(v -> abrirCategoria(ModuleStructure.BAS_PALABRAS, "Palabras básicas"));
        }

        if (itemVerbos != null) {
            itemVerbos.setOnClickListener(v -> abrirCategoria(ModuleStructure.BAS_VERBOS, "Verbos"));
        }

        if (itemEmociones != null) {
            itemEmociones.setOnClickListener(v -> abrirCategoria(ModuleStructure.BAS_EMOCIONES, "Emociones y Sentimientos"));
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v -> abrirPantalla(AbecedarioMenuActivity.class));
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v -> abrirPantallaPrivada(Progreso.class));
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v -> abrirPantallaPrivada(Perfil.class));
        }
    }

    private void abrirCategoria(String categoryKey, String titulo) {
        Intent intent = new Intent(this, CategoriaListaActivity.class);

        intent.putExtra("MODE", CategoriaListaActivity.MODE_ITEMS);
        intent.putExtra("MODULE_KEY", ModuleStructure.BASICO);
        intent.putExtra("SECTION_ID", categoryKey);
        intent.putExtra("SECTION_TITLE", titulo);

        intent.putExtra("CATEGORY_KEY", categoryKey);
        intent.putExtra("TITLE", titulo);

        startActivity(intent);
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