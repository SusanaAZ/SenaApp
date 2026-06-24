package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Juegos extends BaseActivity {

    private View itemMemoria;
    private View itemAdivinanzas;
    private View itemCrucigrama;
    private View itemParejas;

    private View btnRegresar;

    private View navDiccionario;
    private View navProgreso;
    private View navPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_juegos);
        setupGlobalChatButton();

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        itemMemoria = findViewByIdSeguro(R.id.itemMemoria);
        itemAdivinanzas = findViewByIdSeguro(R.id.itemAdivinanzas);
        itemCrucigrama = findViewByIdSeguro(R.id.itemCrucigrama);

        /*
         * Si agregas una tarjeta para parejas en activity_juegos.xml,
         * ponle android:id="@+id/itemParejas".
         * Si no existe, no truena.
         */
        itemParejas = findViewByIdSeguro(getIdPorNombre("itemParejas"));

        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);

        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarEventos() {
        if (itemMemoria != null) {
            itemMemoria.setOnClickListener(v ->
                    abrirActividad(JuegoMemoriaActivity.class)
            );
        }

        if (itemParejas != null) {
            itemParejas.setOnClickListener(v ->
                    abrirActividad(JuegoParejasActivity.class)
            );
        }

        if (itemAdivinanzas != null) {
            itemAdivinanzas.setOnClickListener(v ->
                    abrirJuegoPremium(JuegoAdivinanzaActivity.class, "Adivinanzas")
            );
        }

        if (itemCrucigrama != null) {
            itemCrucigrama.setOnClickListener(v ->
                    abrirJuegoPremium(JuegoCrucigramaActivity.class, "Crucigrama")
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

    private void abrirJuegoPremium(Class<?> clase, String nombreJuego) {
        if (!AdminSesiones.isLoggedIn(this)) {
            Toast.makeText(this, "Inicia sesión para jugar " + nombreJuego, Toast.LENGTH_SHORT).show();
            abrirLogin();
            return;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, nombreJuego + " forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            abrirActividad(PremiumActivity.class);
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
        abrirPrimeraPantallaDisponible(
                "com.example.sena.InicioSesion",
                "com.example.sena.Login",
                "com.example.sena.IniciarSesion",
                "com.example.sena.LoginActivity"
        );
    }

    private void regresarInicio() {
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
                // Probamos el siguiente nombre.
            } catch (Exception e) {
                Toast.makeText(this, "No se pudo abrir la pantalla", Toast.LENGTH_SHORT).show();
                return false;
            }
        }

        return false;
    }

    private int getIdPorNombre(String nombreId) {
        return getResources().getIdentifier(nombreId, "id", getPackageName());
    }

    @SuppressWarnings("unchecked")
    private <T extends View> T findViewByIdSeguro(int id) {
        if (id == 0) return null;

        try {
            return (T) findViewById(id);
        } catch (Exception e) {
            return null;
        }
    }
}