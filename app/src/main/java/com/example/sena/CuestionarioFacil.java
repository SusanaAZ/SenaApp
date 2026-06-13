package com.example.sena;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CuestionarioFacil extends AppCompatActivity {

    private TextView tvPregunta;
    private TextView tvPuntos;
    private RadioGroup rgOpciones;
    private RadioButton rb1;
    private RadioButton rb2;
    private RadioButton rb3;
    private Button btnSiguiente;
    private Button btnSalir;
    private ProgressBar progressFacil;

    private int preguntaActual = 0;
    private int puntos = 0;
    private boolean respondiendo = false;

    private final String[] preguntas = {
            "¿Qué significa LSM?",
            "¿La Lengua de Señas Mexicana es un idioma?",
            "¿Con qué parte del cuerpo se realizan las señas?"
    };

    private final String[][] opciones = {
            {"Lengua de Señas Mexicana", "Lenguaje Sonoro Manual", "Lengua Social Moderna"},
            {"Sí, es un idioma completo", "No, solo son gestos", "Solo es apoyo visual"},
            {"Con las manos", "Con los pies", "Con objetos"}
    };

    private final int[] respuestasCorrectas = {
            0,
            0,
            0
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cuestionario_facil);

        inicializarVistas();
        configurarEventos();
        cargarPregunta();
    }

    private void inicializarVistas() {
        tvPregunta = findViewById(R.id.tvPregunta);
        tvPuntos = findViewById(R.id.tvPuntos);
        rgOpciones = findViewById(R.id.rgOpciones);

        rb1 = findViewById(R.id.rbOpcion1);
        rb2 = findViewById(R.id.rbOpcion2);
        rb3 = findViewById(R.id.rbOpcion3);

        btnSiguiente = findViewById(R.id.btnSiguiente);
        btnSalir = findViewById(R.id.btnSalir);

        progressFacil = findViewById(R.id.progressFacil);

        if (progressFacil != null) {
            progressFacil.setMax(preguntas.length);
            progressFacil.setProgress(1);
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

        if (progressFacil != null) {
            progressFacil.setProgress(preguntaActual + 1);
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
        Administracion.sumarPuntosLogged(this, puntos);
        Administracion.registrarLeccionCompletadaLogged(this);

        HistorialManager.registrarActividad(
                this,
                "Cuestionario",
                "Cuestionario Fácil",
                "Completaste el cuestionario fácil con " + puntos + " puntos.",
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
}