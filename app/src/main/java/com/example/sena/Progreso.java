package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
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

public class Progreso extends AppCompatActivity {
=======
public class Progreso extends BaseActivity {
>>>>>>> 495f3f61330dc4d3f3428bb3373c8aeebdb4c7e4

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

    private SesionManager sesionManager;
    private ProgresoApi progresoApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progreso);
        setupGlobalChatButton();

        sesionManager = new SesionManager(this);
        progresoApi = ApiClient.getRetrofit().create(ProgresoApi.class);

        inicializarVistas();
        configurarEventos();
        cargarProgreso();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarProgreso();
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

    private void cargarProgreso() {
        if (!sesionManager.haySesion()) {
            pintarInvitado();
            return;
        }

        if (tvTituloProgreso != null) {
            tvTituloProgreso.setText("Progreso");
        }

        progresoApi.obtenerMiProgreso(sesionManager.getBearerToken()).enqueue(new Callback<ProgresoResponse>() {
            @Override
            public void onResponse(Call<ProgresoResponse> call, Response<ProgresoResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    pintarProgreso(response.body());
                } else {
                    Toast.makeText(Progreso.this, "No se pudo cargar el progreso", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ProgresoResponse> call, Throwable t) {
                Toast.makeText(Progreso.this, "No se pudo conectar con el servidor", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void pintarProgreso(ProgresoResponse progreso) {
        int puntos = valorSeguro(progreso.getPuntos());
        int nivel = valorSeguro(progreso.getNivel());
        int racha = valorSeguro(progreso.getRacha());
        int leccionesHoy = valorSeguro(progreso.getLeccionesHoy());
        int leccionesCompletadas = valorSeguro(progreso.getLeccionesCompletadas());

        int puntosSiguiente = puntosParaSiguienteNivel(nivel);
        int puntosEnNivel = puntos % 100;

        if (tvTituloNivel != null) {
            tvTituloNivel.setText("NIVEL " + nivel);
        }

        if (tvSubnivel != null) {
            tvSubnivel.setText(puntos + " puntos de experiencia");
        }

        if (progressNivel != null) {
            progressNivel.setMax(puntosSiguiente);
            progressNivel.setProgress(Math.min(puntosEnNivel, puntosSiguiente));
        }

        if (tvProgresoNivel != null) {
            tvProgresoNivel.setText(Math.min(puntosEnNivel, puntosSiguiente) + "/" + puntosSiguiente);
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
            tvLogrosTitulo.setText("LOGROS");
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

        if (tvLogrosTitulo != null) {
            tvLogrosTitulo.setText("LOGROS");
        }
    }

    private int valorSeguro(Integer valor) {
        return valor == null ? 0 : valor;
    }

    private int puntosParaSiguienteNivel(int nivel) {
        return 100;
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