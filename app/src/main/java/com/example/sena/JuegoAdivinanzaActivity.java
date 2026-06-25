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
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class JuegoAdivinanzaActivity extends AppCompatActivity {

    private VideoView videoView;
    private ImageView imgAdivinanza;
    private TextView tvLetra;
    private TextView tvPuntos;

    private Button btn1;
    private Button btn2;
    private Button btn3;
    private Button btnSalir;

    private int puntos = 0;
    private int preguntaActual = 0;
    private boolean respondiendo = false;
    private SesionManager sesionManager;

    private final int[] recursos = {
            R.drawable.a,
            R.raw.perro,
            R.raw.pollo
    };

    private final boolean[] esVideo = {
            false,
            true,
            true
    };

    private final String[][] opciones = {
            {"A", "B", "C"},
            {"Gato", "Perro", "Vaca"},
            {"Pollo", "Pantalón", "Zapato"}
    };

    private final int[] respuestasCorrectas = {
            0,
            1,
            0
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sesionManager = new SesionManager(this);

        if (!validarAccesoPremium()) {
            return;
        }

        setContentView(R.layout.activity_juego_adivinanza);

        inicializarVistas();
        configurarEventos();
        cargarPregunta();
    }

    private boolean validarAccesoPremium() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para jugar Adivinanzas", Toast.LENGTH_SHORT).show();
            finish();
            return false;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Adivinanzas forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            startActivity(new android.content.Intent(this, PremiumActivity.class));
            finish();
            return false;
        }

        return true;
    }

    private void inicializarVistas() {
        videoView = findViewById(R.id.videoAdivinanza);
        tvLetra = findViewById(R.id.tvLetra);
        tvPuntos = findViewById(R.id.tvPuntos);

        btn1 = findViewById(R.id.btnOpcion1);
        btn2 = findViewById(R.id.btnOpcion2);
        btn3 = findViewById(R.id.btnOpcion3);
        btnSalir = findViewById(R.id.btnSalir);

        int imgId = getResources().getIdentifier("imgAdivinanza", "id", getPackageName());
        if (imgId != 0) {
            imgAdivinanza = findViewById(imgId);
        }
    }

    private void configurarEventos() {
        btn1.setOnClickListener(v -> verificar(btn1, 0));
        btn2.setOnClickListener(v -> verificar(btn2, 1));
        btn3.setOnClickListener(v -> verificar(btn3, 2));

        btnSalir.setOnClickListener(v -> mostrarConfirmacionSalida());
    }

    private void cargarPregunta() {
        respondiendo = false;

        if (preguntaActual >= recursos.length) {
            finalizarJuego();
            return;
        }

        reiniciarBotones();

        tvPuntos.setText("Puntos: " + puntos);

        btn1.setText(opciones[preguntaActual][0]);
        btn2.setText(opciones[preguntaActual][1]);
        btn3.setText(opciones[preguntaActual][2]);

        if (esVideo[preguntaActual]) {
            mostrarVideo(recursos[preguntaActual]);
        } else {
            mostrarImagenOLetra(recursos[preguntaActual]);
        }
    }

    private void mostrarVideo(int rawRes) {
        if (tvLetra != null) {
            tvLetra.setVisibility(View.GONE);
        }

        if (imgAdivinanza != null) {
            imgAdivinanza.setVisibility(View.GONE);
        }

        videoView.setVisibility(View.VISIBLE);

        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + rawRes);
        videoView.setVideoURI(uri);

        videoView.setOnPreparedListener(mp -> {
            mp.setLooping(true);
            videoView.start();
        });
    }

    private void mostrarImagenOLetra(int drawableRes) {
        if (videoView != null) {
            videoView.stopPlayback();
            videoView.setVisibility(View.GONE);
        }

        if (imgAdivinanza != null) {
            imgAdivinanza.setVisibility(View.VISIBLE);
            imgAdivinanza.setImageResource(drawableRes);

            if (tvLetra != null) {
                tvLetra.setVisibility(View.GONE);
            }
        } else {
            if (tvLetra != null) {
                tvLetra.setVisibility(View.VISIBLE);
                tvLetra.setText("A");
            }
        }
    }

    private void verificar(Button botonSeleccionado, int opcionSeleccionada) {
        if (respondiendo) return;
        respondiendo = true;

        desactivarBotones();

        int correcta = respuestasCorrectas[preguntaActual];
        Button botonCorrecto = obtenerBoton(correcta);

        if (opcionSeleccionada == correcta) {
            puntos += 10;
            marcarCorrecto(botonSeleccionado);
            Toast.makeText(this, "¡Correcto! +10 puntos", Toast.LENGTH_SHORT).show();
        } else {
            puntos = Math.max(0, puntos - 5);
            marcarIncorrecto(botonSeleccionado);
            marcarCorrecto(botonCorrecto);
            Toast.makeText(this, "Incorrecto -5 puntos", Toast.LENGTH_SHORT).show();
        }

        tvPuntos.setText("Puntos: " + puntos);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            preguntaActual++;
            cargarPregunta();
        }, 900);
    }

    private Button obtenerBoton(int index) {
        if (index == 0) return btn1;
        if (index == 1) return btn2;
        return btn3;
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
        if (boton == null) return;
        boton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#16A34A")));
        boton.setTextColor(Color.WHITE);
    }

    private void marcarIncorrecto(Button boton) {
        if (boton == null) return;
        boton.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#DC2626")));
        boton.setTextColor(Color.WHITE);
    }

    private void finalizarJuego() {
        if (videoView != null) {
            videoView.stopPlayback();
        }

        ProgresoBackendHelper.sumarPuntos(
                this,
                puntos,
                "Juego Premium",
                "Adivinanzas",
                "Completaste el juego de adivinanzas con " + puntos + " puntos."
        );

        new AlertDialog.Builder(this)
                .setTitle("Juego terminado")
                .setMessage("Puntaje final: " + puntos + " puntos.\n\nSe agregaron a tu progreso.")
                .setCancelable(false)
                .setPositiveButton("Reintentar", (dialog, which) -> reiniciarJuego())
                .setNegativeButton("Salir", (dialog, which) -> finish())
                .show();
    }

    private void reiniciarJuego() {
        preguntaActual = 0;
        puntos = 0;
        cargarPregunta();
    }

    private void mostrarConfirmacionSalida() {
        new AlertDialog.Builder(this)
                .setTitle("Salir del juego")
                .setMessage("¿Seguro que quieres salir? Tu puntaje de este intento no se guardará.")
                .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}