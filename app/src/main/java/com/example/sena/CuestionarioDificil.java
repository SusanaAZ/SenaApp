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

public class CuestionarioDificil extends AppCompatActivity {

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
    private ProgressBar progressDificil;

    private int preguntaActual = 0;
    private int puntos = 0;
    private boolean respondiendo = false;
    private SesionManager sesionManager;

    private final String[] preguntas = {
            "¿Qué seña representa esta palabra?",
            "Observa el recurso, ¿qué letra del abecedario es?",
            "Selecciona la palabra correcta que coincide con la seña"
    };

    private final String[][] opciones = {
            {"Comida", "Cena", "Desayuno"},
            {"B", "C", "D"},
            {"Familia", "Amor", "Caballo"}
    };

    private final int[] respuestasCorrectas = {
            0,
            1,
            2
    };

    /*
     * Recursos:
     * - true  = video en res/raw
     * - false = imagen en res/drawable
     */
    private final int[] recursos = {
            R.raw.comida,
            R.drawable.c,
            R.raw.caballo
    };

    private final boolean[] esVideo = {
            true,
            false,
            true
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sesionManager = new SesionManager(this);

        if (!validarAccesoPremium()) {
            return;
        }

        setContentView(R.layout.activity_cuestionario_dificil);

        inicializarVistas();
        configurarEventos();
        cargarPregunta();
    }

    private boolean validarAccesoPremium() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para acceder al cuestionario difícil", Toast.LENGTH_SHORT).show();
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
        tvPregunta = findViewById(R.id.tvPreguntaDificil);
        tvPuntos = findViewById(R.id.tvPuntosDificil);
        rgOpciones = findViewById(R.id.rgOpcionesDificil);

        rb1 = findViewById(R.id.rbOpcion1Dificil);
        rb2 = findViewById(R.id.rbOpcion2Dificil);
        rb3 = findViewById(R.id.rbOpcion3Dificil);

        videoPregunta = findViewById(R.id.videoPreguntaDificil);
        btnSiguiente = findViewById(R.id.btnSiguienteDificil);
        btnSalir = findViewById(R.id.btnSalirDificil);
        progressDificil = findViewById(R.id.progressDificil);

        /*
         * Este ImageView es opcional.
         * Si lo agregas al XML con android:id="@+id/imgPreguntaDificil",
         * esta clase podrá mostrar imágenes como R.drawable.c.
         */
        int imgId = getResources().getIdentifier("imgPreguntaDificil", "id", getPackageName());
        if (imgId != 0) {
            imgPregunta = findViewById(imgId);
        }

        if (progressDificil != null) {
            progressDificil.setMax(preguntas.length);
            progressDificil.setProgress(1);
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

        if (progressDificil != null) {
            progressDificil.setProgress(preguntaActual + 1);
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

        videoPregunta.setVisibility(View.VISIBLE);

        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + rawRes);
        videoPregunta.setVideoURI(videoUri);

        videoPregunta.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            videoPregunta.start();
        });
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
            /*
             * Si el XML aún no tiene imgPreguntaDificil, no tronamos.
             * Solo dejamos el video oculto y la pregunta sigue mostrando el texto.
             */
            tvPregunta.setText(preguntas[preguntaActual] + "\n\nRecurso visual: letra C");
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
            puntos += 15;
            marcarCorrecto(rbSeleccionado);
            Toast.makeText(this, "Correcto +15 puntos", Toast.LENGTH_SHORT).show();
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

        ProgresoBackendHelper.sumarPuntos(
                this,
                puntos,
                "Cuestionario Premium",
                "Cuestionario Difícil",
                "Completaste el cuestionario difícil con " + puntos + " puntos."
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