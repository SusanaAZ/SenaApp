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

    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sesionManager = new SesionManager(this);

        if (!validarAccesoPremium()) {
            return;
        }

        setContentView(R.layout.activity_avanzado);

        inicializarVistas();
        configurarClicks();
    }

    private boolean validarAccesoPremium() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para acceder a Avanzado", Toast.LENGTH_SHORT).show();
            abrirLogin();
            finish();
            return false;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Avanzado forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, PremiumActivity.class));
            finish();
            return false;
        }

        return true;
    }

    private void inicializarVistas() {
        itemPreposiciones = findViewByIdSeguro(R.id.itemPreposiciones);
        itemConectoresTemporales = findViewByIdSeguro(R.id.itemConectoresTemporales);
        itemAdverbios = findViewByIdSeguro(R.id.itemAdverbios);
        itemComparacionesConectores = findViewByIdSeguro(R.id.itemComparacionesConectores);
        itemMedioAmbiente = findViewByIdSeguro(R.id.itemMedioAmbiente);
        itemNoticiasEventos = findViewByIdSeguro(R.id.itemNoticiasEventos);

        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);
        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (itemPreposiciones != null) {
            itemPreposiciones.setOnClickListener(v -> abrirCategoria(ModuleStructure.AV_PREPOS, "Preposiciones"));
        }

        if (itemConectoresTemporales != null) {
            itemConectoresTemporales.setOnClickListener(v -> abrirCategoria(ModuleStructure.AV_CON_TEMP, "Conectores Temporales"));
        }

        if (itemAdverbios != null) {
            itemAdverbios.setOnClickListener(v -> abrirCategoria(ModuleStructure.AV_ADVERBIOS, "Adverbios"));
        }

        if (itemComparacionesConectores != null) {
            itemComparacionesConectores.setOnClickListener(v -> abrirCategoria(ModuleStructure.AV_COMP_CON, "Comparaciones y Conectores"));
        }

        if (itemMedioAmbiente != null) {
            itemMedioAmbiente.setOnClickListener(v -> abrirCategoria(ModuleStructure.AV_AMBIENTE, "Medio Ambiente"));
        }

        if (itemNoticiasEventos != null) {
            itemNoticiasEventos.setOnClickListener(v -> abrirCategoria(ModuleStructure.AV_NOTICIAS, "Noticias y Eventos"));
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
        intent.putExtra("MODULE_KEY", ModuleStructure.AVANZADO);
        intent.putExtra("SECTION_ID", categoryKey);
        intent.putExtra("SECTION_TITLE", titulo);

        intent.putExtra("CATEGORY_KEY", categoryKey);
        intent.putExtra("TITLE", titulo);

        startActivity(intent);
    }

    private void abrirPantallaPrivada(Class<?> clase) {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para continuar", Toast.LENGTH_SHORT).show();
            abrirLogin();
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

    private void abrirLogin() {
        abrirPantalla(InicioSesion.class);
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