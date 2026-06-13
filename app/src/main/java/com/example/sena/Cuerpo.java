package com.example.sena;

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
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class Cuerpo extends AppCompatActivity {

    private VideoView videoCuerpo;
    private ImageView imgCuerpo;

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
     * en tu proyecto, aunque los nombres no correspondan exactamente a cuerpo.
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
            R.raw.ensalada
    };

    private final String[][] opciones = {
            {"Cabeza", "Brazo", "Pierna"},
            {"Ojo", "Nariz", "Boca"},
            {"Boca", "Ojo", "Pie"},
            {"Nariz", "Espalda", "Mano"},
            {"Oído", "Ojo", "Boca"},
            {"Mano", "Pie", "Nariz"},
            {"Pie", "Brazo", "Cabeza"},
            {"Brazo", "Pierna", "Espalda"},
            {"Pierna", "Mano", "Nariz"},
            {"Espalda", "Cabeza", "Brazo"}
    };

    private final String[] respuestasCorrectas = {
            "Cabeza",
            "Ojo",
            "Boca",
            "Nariz",
            "Oído",
            "Mano",
            "Pie",
            "Brazo",
            "Pierna",
            "Espalda"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuerpo);

        inicializarVistas();
        configurarEventos();
        cargarPregunta();
    }

    private void inicializarVistas() {
        /*
         * Buscamos videoCuerpo por nombre para que NO marque error aunque el ID no exista.
         */
        int videoId = getResources().getIdentifier("videoCuerpo", "id", getPackageName());
        if (videoId != 0) {
            videoCuerpo = findViewById(videoId);
        }

        /*
         * También buscamos imgCuerpo por si tu layout actual tiene ImageView.
         */
        int imgId = getResources().getIdentifier("imgCuerpo", "id", getPackageName());
        if (imgId != 0) {
            imgCuerpo = findViewById(imgId);
        }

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
            tvPregunta.setText("¿Qué parte del cuerpo es?");
        }

        reiniciarBotones();
        cargarRecursoVisual();

        btn1.setText(opciones[indice][0]);
        btn2.setText(opciones[indice][1]);
        btn3.setText(opciones[indice][2]);

        tvProgreso.setText("Pregunta " + (indice + 1) + " de " + videos.length);

        if (progressQuiz != null) {
            progressQuiz.setProgress(indice + 1);
        }
    }

    private void cargarRecursoVisual() {
        /*
         * Si existe VideoView en el XML, reproduce el recurso raw.
         */
        if (videoCuerpo != null) {
            if (imgCuerpo != null) {
                imgCuerpo.setVisibility(View.GONE);
            }

            videoCuerpo.setVisibility(View.VISIBLE);

            Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + videos[indice]);
            videoCuerpo.setVideoURI(uri);

            videoCuerpo.setOnPreparedListener(mp -> {
                mp.setLooping(true);
                videoCuerpo.start();
            });

            return;
        }

        /*
         * Si no existe VideoView pero sí existe ImageView, mostramos placeholder.
         * Esto permite que compile y funcione aunque no tengas videoCuerpo en el XML.
         */
        if (imgCuerpo != null) {
            imgCuerpo.setVisibility(View.VISIBLE);
            imgCuerpo.setImageResource(android.R.drawable.ic_menu_gallery);
            imgCuerpo.setContentDescription("Recurso visual de partes del cuerpo");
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
        detenerVideo();

        int puntosGanados = puntos * 10;

        Administracion.sumarPuntosLogged(this, puntosGanados);
        Administracion.registrarLeccionCompletadaLogged(this);

        HistorialManager.registrarActividad(
                this,
                "Cuestionario",
                "Cuestionario de Partes del Cuerpo",
                "Completaste el cuestionario de partes del cuerpo con " + puntos + " de " + videos.length + " respuestas correctas.",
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

    private void detenerVideo() {
        if (videoCuerpo != null) {
            try {
                videoCuerpo.stopPlayback();
            } catch (Exception ignored) {
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (videoCuerpo != null && videoCuerpo.isPlaying()) {
            videoCuerpo.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (videoCuerpo != null && indice < videos.length && !respondiendo) {
            videoCuerpo.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        detenerVideo();
    }
}