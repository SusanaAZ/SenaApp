package com.example.sena;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CuestionarioIntermedio extends AppCompatActivity {

    private TextView tvPregunta;
    private TextView tvPuntos;
    private RadioGroup rgOpciones;
    private RadioButton rb1;
    private RadioButton rb2;
    private RadioButton rb3;
    private VideoView videoPregunta;
    private ImageView imgPregunta;
    private Button btnSiguiente;
    private Button btnSalir;
    private ProgressBar progressIntermedio;

    private int preguntaActual = 0;
    private int puntos = 0;
    private boolean respondiendo = false;

    private final String[] preguntas = {
            "¿Qué palabra representa este video?",
            "¿Qué letra se muestra en este signo?",
            "¿Cuál de estas opciones es correcta para esta seña?"
    };

    private final String[][] opciones = {
            {"Amor", "Perro", "Amigo"},
            {"A", "B", "C"},
            {"Desayuno", "Cena", "Comida"}
    };

    private final int[] respuestasCorrectas = {
            1,
            0,
            2
    };

    private final int[] recursos = {
            R.raw.perro,
            R.drawable.a,
            R.raw.comida
    };

    private final boolean[] esVideo = {
            true,
            false,
            true
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!validarAccesoPremium()) {
            return;
        }

        setContentView(R.layout.activity_cuestionario_intermedio);

        inicializarVistas();
        configurarEventos();
        cargarPregunta();
    }

    private boolean validarAccesoPremium() {
        if (!AdminSesiones.isLoggedIn(this)) {
            Toast.makeText(this, "Inicia sesión para acceder al cuestionario intermedio", Toast.LENGTH_SHORT).show();
            abrirLogin();
            finish();
            return false;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Este cuestionario es Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, PremiumActivity.class));
            finish();
            return false;
        }

        return true;
    }

    private void inicializarVistas() {
        tvPregunta = findViewById(R.id.tvPreguntaIntermedio);
        tvPuntos = findViewById(R.id.tvPuntosIntermedio);
        rgOpciones = findViewById(R.id.rgOpcionesIntermedio);

        rb1 = findViewById(R.id.rbOpcion1Intermedio);
        rb2 = findViewById(R.id.rbOpcion2Intermedio);
        rb3 = findViewById(R.id.rbOpcion3Intermedio);

        videoPregunta = findViewById(R.id.videoPregunta);
        btnSiguiente = findViewById(R.id.btnSiguienteIntermedio);
        btnSalir = findViewById(R.id.btnSalirIntermedio);
        progressIntermedio = findViewById(R.id.progressIntermedio);

        int imgId = getResources().getIdentifier("imgPreguntaIntermedio", "id", getPackageName());
        if (imgId != 0) {
            imgPregunta = findViewById(imgId);
        }

        if (progressIntermedio != null) {
            progressIntermedio.setMax(preguntas.length);
            progressIntermedio.setProgress(1);
        }
    }

    private void configurarEventos() {
        btnSiguiente.setOnClickListener(v -> verificarRespuesta());
        btnSalir.setOnClickListener(v -> mostrarConfirmacionSalida());
    }

    private void cargarPregunta() {
        respondiendo = false;

        rgOpciones.clearCheck();
        reiniciarOpciones();

        tvPregunta.setText(preguntas[preguntaActual]);

        rb1.setText(opciones[preguntaActual][0]);
        rb2.setText(opciones[preguntaActual][1]);
        rb3.setText(opciones[preguntaActual][2]);

        tvPuntos.setText("Puntos: " + puntos);

        if (progressIntermedio != null) {
            progressIntermedio.setProgress(preguntaActual + 1);
        }

        cargarRecursoPregunta();
    }

    private void cargarRecursoPregunta() {
        if (esVideo[preguntaActual]) {
            mostrarVideo(recursos[preguntaActual]);
        } else {
            mostrarImagen(recursos[preguntaActual]);
        }
    }

    private void mostrarVideo(int rawRes) {
        if (imgPregunta != null) {
            imgPregunta.setVisibility(View.GONE);
        }

        if (videoPregunta != null) {
            videoPregunta.setVisibility(View.VISIBLE);

            Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + rawRes);
            videoPregunta.setVideoURI(videoUri);

            videoPregunta.setOnPreparedListener(mp -> {
                mp.setLooping(true);
                videoPregunta.start();
            });
        }
    }

    private void mostrarImagen(int drawableRes) {
        if (videoPregunta != null) {
            videoPregunta.stopPlayback();
            videoPregunta.setVisibility(View.GONE);
        }

        if (imgPregunta != null) {
            imgPregunta.setVisibility(View.VISIBLE);
            imgPregunta.setImageResource(drawableRes);
        } else {
            tvPregunta.setText(preguntas[preguntaActual] + "\n\nRecurso visual: letra A");
        }
    }

    private void verificarRespuesta() {
        if (respondiendo) return;

        int seleccion = rgOpciones.getCheckedRadioButtonId();

        if (seleccion == -1) {
            Toast.makeText(this, "Selecciona una opción", Toast.LENGTH_SHORT).show();
            return;
        }

        respondiendo = true;
        btnSiguiente.setEnabled(false);

        int respuestaSeleccionada =
                seleccion == rb1.getId() ? 0 :
                        seleccion == rb2.getId() ? 1 : 2;

        RadioButton rbSeleccionado = obtenerRadioPorIndice(respuestaSeleccionada);
        RadioButton rbCorrecto = obtenerRadioPorIndice(respuestasCorrectas[preguntaActual]);

        if (respuestaSeleccionada == respuestasCorrectas[preguntaActual]) {
            puntos += 10;
            marcarCorrecto(rbSeleccionado);
            Toast.makeText(this, "Correcto +10 puntos", Toast.LENGTH_SHORT).show();
        } else {
            marcarIncorrecto(rbSeleccionado);
            marcarCorrecto(rbCorrecto);
            Toast.makeText(this, "Incorrecto", Toast.LENGTH_SHORT).show();
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            preguntaActual++;

            if (preguntaActual < preguntas.length) {
                cargarPregunta();
            } else {
                finalizarCuestionario();
            }
        }, 900);
    }

    private RadioButton obtenerRadioPorIndice(int indice) {
        if (indice == 0) return rb1;
        if (indice == 1) return rb2;
        return rb3;
    }

    private void reiniciarOpciones() {
        btnSiguiente.setEnabled(true);

        rb1.setEnabled(true);
        rb2.setEnabled(true);
        rb3.setEnabled(true);

        rb1.setBackgroundResource(R.drawable.bg_option_blue);
        rb2.setBackgroundResource(R.drawable.bg_option_purple);
        rb3.setBackgroundResource(R.drawable.bg_option_coral);

        rb1.setBackgroundTintList(null);
        rb2.setBackgroundTintList(null);
        rb3.setBackgroundTintList(null);

        rb1.setTextColor(Color.parseColor("#075985"));
        rb2.setTextColor(Color.parseColor("#6B21A8"));
        rb3.setTextColor(Color.parseColor("#BE123C"));

        rb1.setButtonTintList(ColorStateList.valueOf(Color.parseColor("#0284C7")));
        rb2.setButtonTintList(ColorStateList.valueOf(Color.parseColor("#7E22CE")));
        rb3.setButtonTintList(ColorStateList.valueOf(Color.parseColor("#E11D48")));
    }

    private void marcarCorrecto(RadioButton radioButton) {
        if (radioButton == null) return;

        radioButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#16A34A")));
        radioButton.setTextColor(Color.WHITE);
        radioButton.setButtonTintList(ColorStateList.valueOf(Color.WHITE));
    }

    private void marcarIncorrecto(RadioButton radioButton) {
        if (radioButton == null) return;

        radioButton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#DC2626")));
        radioButton.setTextColor(Color.WHITE);
        radioButton.setButtonTintList(ColorStateList.valueOf(Color.WHITE));
    }

    private void finalizarCuestionario() {
        if (videoPregunta != null) {
            videoPregunta.stopPlayback();
        }

        Administracion.sumarPuntosLogged(this, puntos);
        Administracion.registrarLeccionCompletadaLogged(this);

        HistorialManager.registrarActividad(
                this,
                "Cuestionario Premium",
                "Cuestionario Intermedio",
                "Completaste el cuestionario intermedio con " + puntos + " puntos.",
                puntos
        );

        new AlertDialog.Builder(this)
                .setTitle("Cuestionario terminado")
                .setMessage("Puntaje final: " + puntos + " puntos.\n\nSe agregaron a tu progreso.")
                .setCancelable(false)
                .setPositiveButton("Reintentar", (dialog, which) -> reiniciarCuestionario())
                .setNegativeButton("Salir", (dialog, which) -> finish())
                .show();
    }

    private void reiniciarCuestionario() {
        preguntaActual = 0;
        puntos = 0;
        cargarPregunta();
    }

    private void mostrarConfirmacionSalida() {
        new AlertDialog.Builder(this)
                .setTitle("Salir del cuestionario")
                .setMessage("¿Seguro que quieres salir? Tu avance de este intento no se guardará.")
                .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void abrirLogin() {
        try {
            startActivity(new Intent(this, InicioSesion.class));
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla de inicio de sesión no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (videoPregunta != null && videoPregunta.isPlaying()) {
            videoPregunta.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (videoPregunta != null
                && preguntaActual < preguntas.length
                && !respondiendo
                && esVideo[preguntaActual]) {
            videoPregunta.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (videoPregunta != null) {
            videoPregunta.stopPlayback();
        }
    }
}