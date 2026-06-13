package com.example.sena;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Numeros extends AppCompatActivity {

    private VideoView videoNumero;
    private TextView tvPregunta;
    private TextView tvProgreso;
    private ProgressBar progressQuiz;

    private Button btn1;
    private Button btn2;
    private Button btn3;
    private Button btnSalir;

    private int indice = 0;
    private int puntos = 0;
    private boolean respondiendo = false;

    /*
     * Estos recursos se quedan así porque son los que existen actualmente
     * en tu proyecto, aunque los nombres no correspondan exactamente a números.
     */
    private final int[] videos = {
            R.raw.desayuno,
            R.raw.comida,
            R.raw.cena,
            R.raw.manzana,
            R.raw.pan,
            R.raw.leche,
            R.raw.huevo,
            R.raw.arroz,
            R.raw.pescado,
            R.raw.ensalada,
            R.raw.desayuno,
            R.raw.comida,
            R.raw.cena,
            R.raw.manzana,
            R.raw.pan,
            R.raw.leche,
            R.raw.huevo,
            R.raw.arroz,
            R.raw.pescado,
            R.raw.ensalada
    };

    private final String[][] opciones = {
            {"1", "2", "3"},
            {"2", "1", "5"},
            {"3", "4", "1"},
            {"4", "6", "2"},
            {"5", "3", "7"},
            {"6", "8", "4"},
            {"7", "9", "6"},
            {"8", "10", "5"},
            {"9", "7", "11"},
            {"10", "8", "12"},
            {"11", "13", "9"},
            {"12", "10", "14"},
            {"13", "11", "15"},
            {"14", "12", "16"},
            {"15", "14", "17"},
            {"16", "15", "18"},
            {"17", "19", "16"},
            {"18", "20", "17"},
            {"19", "18", "20"},
            {"20", "19", "18"}
    };

    private final String[] respuestasCorrectas = {
            "1", "2", "3", "4", "5",
            "6", "7", "8", "9", "10",
            "11", "12", "13", "14", "15",
            "16", "17", "18", "19", "20"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numeros);

        inicializarVistas();
        configurarEventos();
        cargarPregunta();
    }

    private void inicializarVistas() {
        videoNumero = findViewById(R.id.videoNumero);
        tvPregunta = findViewById(R.id.tvPregunta);
        tvProgreso = findViewById(R.id.tvProgreso);
        progressQuiz = findViewById(R.id.progressQuiz);

        btn1 = findViewById(R.id.btnOpcion1);
        btn2 = findViewById(R.id.btnOpcion2);
        btn3 = findViewById(R.id.btnOpcion3);
        btnSalir = findViewById(R.id.btnSalir);

        if (progressQuiz != null) {
            progressQuiz.setMax(videos.length);
            progressQuiz.setProgress(1);
        }
    }

    private void configurarEventos() {
        btn1.setOnClickListener(v -> verificarRespuesta(btn1));
        btn2.setOnClickListener(v -> verificarRespuesta(btn2));
        btn3.setOnClickListener(v -> verificarRespuesta(btn3));

        btnSalir.setOnClickListener(v -> mostrarConfirmacionSalida());
    }

    private void cargarPregunta() {
        respondiendo = false;

        if (tvPregunta != null) {
            tvPregunta.setText("¿Qué número es?");
        }

        reiniciarBotones();

        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + videos[indice]);
        videoNumero.setVideoURI(uri);

        videoNumero.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            videoNumero.start();
        });

        btn1.setText(opciones[indice][0]);
        btn2.setText(opciones[indice][1]);
        btn3.setText(opciones[indice][2]);

        tvProgreso.setText("Pregunta " + (indice + 1) + " de " + videos.length);

        if (progressQuiz != null) {
            progressQuiz.setProgress(indice + 1);
        }
    }

    private void verificarRespuesta(Button botonSeleccionado) {
        if (respondiendo) return;
        respondiendo = true;

        desactivarBotones();

        String respuesta = botonSeleccionado.getText().toString();
        String correcta = respuestasCorrectas[indice];

        Button botonCorrecto = obtenerBotonPorTexto(correcta);

        if (respuesta.equals(correcta)) {
            puntos++;
            marcarCorrecto(botonSeleccionado);
            Toast.makeText(this, "¡Correcto!", Toast.LENGTH_SHORT).show();
        } else {
            marcarIncorrecto(botonSeleccionado);

            if (botonCorrecto != null) {
                marcarCorrecto(botonCorrecto);
            }

            Toast.makeText(this, "Incorrecto", Toast.LENGTH_SHORT).show();
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            indice++;

            if (indice < videos.length) {
                cargarPregunta();
            } else {
                finalizarCuestionario();
            }
        }, 900);
    }

    private Button obtenerBotonPorTexto(String texto) {
        if (btn1.getText().toString().equals(texto)) return btn1;
        if (btn2.getText().toString().equals(texto)) return btn2;
        if (btn3.getText().toString().equals(texto)) return btn3;
        return null;
    }

    private void reiniciarBotones() {
        btn1.setEnabled(true);
        btn2.setEnabled(true);
        btn3.setEnabled(true);

        btn1.setBackgroundResource(R.drawable.bg_option_blue);
        btn2.setBackgroundResource(R.drawable.bg_option_purple);
        btn3.setBackgroundResource(R.drawable.bg_option_coral);

        btn1.setBackgroundTintList(null);
        btn2.setBackgroundTintList(null);
        btn3.setBackgroundTintList(null);

        btn1.setTextColor(Color.parseColor("#075985"));
        btn2.setTextColor(Color.parseColor("#6B21A8"));
        btn3.setTextColor(Color.parseColor("#BE123C"));
    }

    private void desactivarBotones() {
        btn1.setEnabled(false);
        btn2.setEnabled(false);
        btn3.setEnabled(false);
    }

    private void marcarCorrecto(Button boton) {
        boton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#16A34A")));
        boton.setTextColor(Color.WHITE);
    }

    private void marcarIncorrecto(Button boton) {
        boton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#DC2626")));
        boton.setTextColor(Color.WHITE);
    }

    private void finalizarCuestionario() {
        if (videoNumero != null) {
            videoNumero.stopPlayback();
        }

        int puntosGanados = puntos * 10;

        Administracion.sumarPuntosLogged(this, puntosGanados);
        Administracion.registrarLeccionCompletadaLogged(this);

        HistorialManager.registrarActividad(
                this,
                "Cuestionario",
                "Cuestionario de Números",
                "Completaste el cuestionario de números con " + puntos + " de " + videos.length + " respuestas correctas.",
                puntosGanados
        );

        new AlertDialog.Builder(this)
                .setTitle("Cuestionario terminado")
                .setMessage("Tu puntaje fue " + puntos + " de " + videos.length + ".\n\nGanaste +" + puntosGanados + " puntos.")
                .setCancelable(false)
                .setPositiveButton("Reintentar", (dialog, which) -> reiniciarCuestionario())
                .setNegativeButton("Salir", (dialog, which) -> finish())
                .show();
    }

    private void reiniciarCuestionario() {
        indice = 0;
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

        if (videoNumero != null && videoNumero.isPlaying()) {
            videoNumero.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (videoNumero != null && indice < videos.length && !respondiendo) {
            videoNumero.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (videoNumero != null) {
            videoNumero.stopPlayback();
        }
    }
}