package com.example.sena;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

<<<<<<< HEAD
import com.example.sena.api.ApiClient;
import com.example.sena.api.ProgresoApi;
import com.example.sena.dto.ProgresoResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Perfil extends AppCompatActivity {
=======
public class Perfil extends BaseActivity {
>>>>>>> 495f3f61330dc4d3f3428bb3373c8aeebdb4c7e4

    private TextView tvNombre;
    private TextView tvNivel;
    private ImageView imgAvatar;
    private ImageView btnSettings;

    private View layoutProgreso;
    private View btnRegresar;

    private TextView btnX;
    private TextView btnInstagram;
    private TextView btnFacebook;

    private LinearLayout navDiccionario;
    private LinearLayout navProgreso;
    private LinearLayout navPerfil;

    private SesionManager sesionManager;
    private ProgresoApi progresoApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);
        setupGlobalChatButton();

        sesionManager = new SesionManager(this);
        progresoApi = ApiClient.getRetrofit().create(ProgresoApi.class);

        inicializarVistas();
        pintarPerfilBase();
        cargarProgreso();
        configurarEventos();
    }

    @Override
    protected void onResume() {
        super.onResume();
        pintarPerfilBase();
        cargarProgreso();
    }

    private void inicializarVistas() {
        tvNombre = findViewByIdSeguro(R.id.tvNombre);
        tvNivel = findViewByIdSeguro(R.id.tvNivel);
        imgAvatar = findViewByIdSeguro(R.id.imgAvatar);
        btnSettings = findViewByIdSeguro(R.id.btnSettings);

        layoutProgreso = findViewByIdSeguro(R.id.layoutProgreso);
        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);

        btnX = findViewByIdSeguro(R.id.btnX);
        btnInstagram = findViewByIdSeguro(R.id.btnInstagram);
        btnFacebook = findViewByIdSeguro(R.id.btnFacebook);

        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void pintarPerfilBase() {
        if (!sesionManager.haySesion()) {
            if (tvNombre != null) tvNombre.setText("Invitado");
            if (tvNivel != null) tvNivel.setText("Sin sesión");
            if (imgAvatar != null) imgAvatar.setImageResource(R.drawable.ic_perfil);
            return;
        }

        String nombre = sesionManager.getNombre();

        if (TextUtils.isEmpty(nombre)) {
            nombre = sesionManager.getUsername();
        }

        if (TextUtils.isEmpty(nombre)) {
            nombre = "Usuario SENA";
        }

        if (tvNombre != null) {
            tvNombre.setText(nombre);
        }

        if (tvNivel != null) {
            tvNivel.setText("Cargando progreso...");
        }

        if (imgAvatar != null) {
            imgAvatar.setImageResource(R.drawable.ic_perfil);
        }
    }

    private void cargarProgreso() {
        if (!sesionManager.haySesion()) {
            return;
        }

        String token = sesionManager.getBearerToken();

        if (TextUtils.isEmpty(token)) {
            if (tvNivel != null) tvNivel.setText("Sesión no válida");
            return;
        }

        progresoApi.obtenerMiProgreso(token).enqueue(new Callback<ProgresoResponse>() {
            @Override
            public void onResponse(Call<ProgresoResponse> call, Response<ProgresoResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    ProgresoResponse progreso = response.body();

                    int nivel = valorSeguro(progreso.getNivel());
                    int puntos = valorSeguro(progreso.getPuntos());

                    if (tvNivel != null) {
                        tvNivel.setText("Nivel " + nivel + " · " + puntos + " XP");
                    }
                } else {
                    if (tvNivel != null) {
                        tvNivel.setText("Progreso no disponible");
                    }
                }
            }

            @Override
            public void onFailure(Call<ProgresoResponse> call, Throwable t) {
                if (tvNivel != null) {
                    tvNivel.setText("Sin conexión al progreso");
                }
            }
        });
    }

    private int valorSeguro(Integer valor) {
        return valor == null ? 0 : valor;
    }

    private void configurarEventos() {
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> abrirActividad(Configuracion.class));
        }

        if (layoutProgreso != null) {
            layoutProgreso.setOnClickListener(v -> abrirActividad(Progreso.class));
        }

        if (btnX != null) {
            btnX.setOnClickListener(v -> abrirLink("https://x.com/"));
        }

        if (btnInstagram != null) {
            btnInstagram.setOnClickListener(v -> abrirLink("https://www.instagram.com/"));
        }

        if (btnFacebook != null) {
            btnFacebook.setOnClickListener(v -> abrirLink("https://www.facebook.com/"));
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v -> abrirActividad(AbecedarioMenuActivity.class));
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v -> abrirActividad(Progreso.class));
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v ->
                    Toast.makeText(this, "Ya estás en Perfil", Toast.LENGTH_SHORT).show()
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

    private void abrirLink(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show();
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