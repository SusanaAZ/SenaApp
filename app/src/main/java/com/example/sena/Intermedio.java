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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!validarAccesoPremium()) {
            return;
        }

        setContentView(R.layout.activity_intermedio);
        setupGlobalChatButton();

        inicializarVistas();
        configurarClicks();
    }

    private boolean validarAccesoPremium() {
        if (!AdminSesiones.isLoggedIn(this)) {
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
        itemOficiosProfesiones = findViewById(R.id.itemOficiosProfesiones);
        itemAdjetivos = findViewById(R.id.itemAdjetivos);
        itemPreguntas = findViewById(R.id.itemPreguntas);
        itemNegaciones = findViewById(R.id.itemNegaciones);
        itemFrasesCotidianas = findViewById(R.id.itemFrasesCotidianas);
        itemTransporte = findViewById(R.id.itemTransporte);
        itemLugares = findViewById(R.id.itemLugares);

        btnRegresar = findViewById(R.id.btnRegresar);
        navDiccionario = findViewById(R.id.navDiccionario);
        navProgreso = findViewById(R.id.navProgreso);
        navPerfil = findViewById(R.id.navPerfil);
    }

    private void configurarClicks() {
        if (itemOficiosProfesiones != null) {
            itemOficiosProfesiones.setOnClickListener(v ->
                    abrirCategoria("INT_OFICIOS", "Oficios y Profesiones")
            );
        }

        if (itemAdjetivos != null) {
            itemAdjetivos.setOnClickListener(v ->
                    abrirCategoria("INT_ADJETIVOS", "Adjetivos")
            );
        }

        if (itemPreguntas != null) {
            itemPreguntas.setOnClickListener(v ->
                    abrirCategoria("INT_PREGUNTAS", "Preguntas")
            );
        }

        if (itemNegaciones != null) {
            itemNegaciones.setOnClickListener(v ->
                    abrirCategoria("INT_NEG_AFIR", "Negaciones y Afirmaciones")
            );
        }

        if (itemFrasesCotidianas != null) {
            itemFrasesCotidianas.setOnClickListener(v ->
                    abrirCategoria("INT_FRASES", "Frases Cotidianas")
            );
        }

        if (itemTransporte != null) {
            itemTransporte.setOnClickListener(v ->
                    abrirCategoria("INT_TRANS_DIR", "Transporte y Direcciones")
            );
        }

        if (itemLugares != null) {
            itemLugares.setOnClickListener(v ->
                    abrirCategoria("INT_LUGARES", "Lugares")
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

    private void abrirCategoria(String categoryKey, String titulo) {
        Intent intent = new Intent(this, CategoriaListaActivity.class);

        intent.putExtra("MODE", CategoriaListaActivity.MODE_ITEMS);
        intent.putExtra("MODULE_KEY", ModuleStructure.INTERMEDIO);
        intent.putExtra("CATEGORY_KEY", categoryKey);
        intent.putExtra("TITLE", titulo);

        startActivity(intent);
    }

    private void abrirLogin() {
        abrirPrimeraPantallaDisponible(
                "com.example.sena.InicioSesion",
                "com.example.sena.Login",
                "com.example.sena.IniciarSesion",
                "com.example.sena.LoginActivity"
        );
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