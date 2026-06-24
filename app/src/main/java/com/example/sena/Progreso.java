package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Progreso extends BaseActivity {

    private TextView tvTituloProgreso;
    private ImageView btnSettings;

    private ImageView iconNivel;
    private TextView tvTituloNivel;
    private TextView tvSubnivel;
    private ProgressBar progressNivel;
    private TextView tvProgresoNivel;

    private ImageView iconRacha;
    private TextView tvTituloRacha;
    private TextView tvSubRacha;

    private ImageView iconLecciones;
    private TextView tvTituloLecciones;
    private TextView tvSubLecciones;

    private TextView tvLogrosTitulo;
    private View gridLogros;

    private Button btnRegresar;

    private LinearLayout navDiccionario;
    private LinearLayout navProgreso;
    private LinearLayout navPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progreso);
        setupGlobalChatButton();

        inicializarVistas();
        configurarEventos();
        pintarProgreso();
    }

    @Override
    protected void onResume() {
        super.onResume();
        pintarProgreso();
    }

    private void inicializarVistas() {
        tvTituloProgreso = findViewByIdSeguro(R.id.tvTituloProgreso);
        btnSettings = findViewByIdSeguro(R.id.btnSettings);

        iconNivel = findViewByIdSeguro(R.id.iconNivel);
        tvTituloNivel = findViewByIdSeguro(R.id.tvTituloNivel);
        tvSubnivel = findViewByIdSeguro(R.id.tvSubnivel);
        progressNivel = findViewByIdSeguro(R.id.progressNivel);
        tvProgresoNivel = findViewByIdSeguro(R.id.tvProgresoNivel);

        iconRacha = findViewByIdSeguro(R.id.iconRacha);
        tvTituloRacha = findViewByIdSeguro(R.id.tvTituloRacha);
        tvSubRacha = findViewByIdSeguro(R.id.tvSubRacha);

        iconLecciones = findViewByIdSeguro(R.id.iconLecciones);
        tvTituloLecciones = findViewByIdSeguro(R.id.tvTituloLecciones);
        tvSubLecciones = findViewByIdSeguro(R.id.tvSubLecciones);

        tvLogrosTitulo = findViewByIdSeguro(R.id.tvLogrosTitulo);
        gridLogros = findViewByIdSeguro(R.id.gridLogros);

        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);

        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void configurarEventos() {
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> abrirActividad(Configuracion.class));
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v -> abrirActividad(AbecedarioMenuActivity.class));
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v ->
                    Toast.makeText(this, "Ya estás en Progreso", Toast.LENGTH_SHORT).show()
            );
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v -> abrirActividad(Perfil.class));
        }
    }

    private void pintarProgreso() {
        String user = AdminSesiones.getLoggedUser(this);

        if (TextUtils.isEmpty(user)) {
            pintarInvitado();
            return;
        }

        int puntos = Administracion.getPuntos(this, user);
        int nivel = Administracion.getNivel(this, user);
        int racha = Administracion.getRacha(this, user);
        int leccionesHoy = Administracion.getLeccionesHoy(this, user);
        int leccionesCompletadas = Administracion.getLeccionesCompletadas(this, user);
        boolean premium = PremiumManager.esPremium(this);

        int puntosSiguiente = Administracion.puntosParaSiguienteNivel(nivel);

        if (tvTituloProgreso != null) {
            tvTituloProgreso.setText("Progreso");
        }

        if (tvTituloNivel != null) {
            tvTituloNivel.setText("NIVEL " + nivel);
        }

        if (tvSubnivel != null) {
            tvSubnivel.setText(puntos + " puntos de experiencia");
        }

        if (progressNivel != null) {
            progressNivel.setMax(puntosSiguiente);
            progressNivel.setProgress(Math.min(puntos, puntosSiguiente));
        }

        if (tvProgresoNivel != null) {
            tvProgresoNivel.setText(Math.min(puntos, puntosSiguiente) + "/" + puntosSiguiente);
        }

        if (tvTituloRacha != null) {
            tvTituloRacha.setText("RACHA");
        }

        if (tvSubRacha != null) {
            tvSubRacha.setText(racha + " días consecutivos");
        }

        if (tvTituloLecciones != null) {
            tvTituloLecciones.setText("LECCIONES");
        }

        if (tvSubLecciones != null) {
            tvSubLecciones.setText(leccionesHoy + " hoy · " + leccionesCompletadas + " completadas");
        }

        if (tvLogrosTitulo != null) {
            tvLogrosTitulo.setText(premium ? "LOGROS PREMIUM" : "LOGROS");
        }
    }

    private void pintarInvitado() {
        if (tvTituloNivel != null) {
            tvTituloNivel.setText("SIN SESIÓN");
        }

        if (tvSubnivel != null) {
            tvSubnivel.setText("Inicia sesión para guardar tu progreso");
        }

        if (progressNivel != null) {
            progressNivel.setMax(100);
            progressNivel.setProgress(0);
        }

        if (tvProgresoNivel != null) {
            tvProgresoNivel.setText("0/100");
        }

        if (tvTituloRacha != null) {
            tvTituloRacha.setText("RACHA");
        }

        if (tvSubRacha != null) {
            tvSubRacha.setText("0 días consecutivos");
        }

        if (tvTituloLecciones != null) {
            tvTituloLecciones.setText("LECCIONES");
        }

        if (tvSubLecciones != null) {
            tvSubLecciones.setText("0 completadas");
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