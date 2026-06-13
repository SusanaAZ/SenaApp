package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class JuegoMemoriaActivity extends AppCompatActivity {

    private GridLayout grid;
    private TextView tvPuntos;
    private Button btnSalir;

    private ArrayList<String> cartas;

    private TextView carta1 = null;
    private TextView carta2 = null;

    private boolean bloqueado = false;
    private boolean juegoTerminado = false;

    private int pares = 0;
    private int puntos = 0;

    private final int totalPares = 8;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_memoria);

        inicializarVistas();
        configurarEventos();
        iniciarJuego();
    }

    private void inicializarVistas() {
        grid = findViewById(R.id.gridMemorama);
        tvPuntos = findViewById(R.id.tvPuntos);
        btnSalir = findViewById(R.id.btnSalir);
    }

    private void configurarEventos() {
        btnSalir.setOnClickListener(v -> mostrarConfirmacionSalida());
    }

    private void iniciarJuego() {
        juegoTerminado = false;
        bloqueado = false;
        pares = 0;
        puntos = 0;
        carta1 = null;
        carta2 = null;

        tvPuntos.setText("Puntos: 0");

        if (grid != null) {
            grid.removeAllViews();
        }

        cartas = new ArrayList<>();

        String[] letras = {"A", "B", "C", "D", "E", "F", "G", "H"};

        for (String letra : letras) {
            cartas.add(letra);
            cartas.add(letra);
        }

        Collections.shuffle(cartas);

        LayoutInflater inflater = LayoutInflater.from(this);

        for (String valor : cartas) {
            View vista = inflater.inflate(R.layout.item_memorama_card, grid, false);

            TextView tvCarta = vista.findViewById(R.id.tvCarta);
            FrameLayout cardMemorama = vista.findViewById(R.id.cardMemorama);

            tvCarta.setText("?");
            tvCarta.setTag(valor);

            View.OnClickListener listener = v -> manejarClickCarta(tvCarta, cardMemorama);

            tvCarta.setOnClickListener(listener);
            cardMemorama.setOnClickListener(listener);

            grid.addView(vista);
        }
    }

    private void manejarClickCarta(TextView tvCarta, FrameLayout cardMemorama) {
        if (bloqueado || juegoTerminado || tvCarta == null) return;

        if (!"?".contentEquals(tvCarta.getText())) return;

        if (carta1 == tvCarta) return;

        voltear(tvCarta, cardMemorama);

        if (carta1 == null) {
            carta1 = tvCarta;
        } else {
            carta2 = tvCarta;
            comprobar();
        }
    }

    private void voltear(TextView carta, FrameLayout card) {
        carta.setText(carta.getTag().toString());

        if (card != null) {
            card.setBackgroundResource(R.drawable.bg_card_memorama_selected);
        }
    }

    private void comprobar() {
        bloqueado = true;

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (carta1 == null || carta2 == null) {
                reiniciarSeleccion();
                return;
            }

            View card1 = (View) carta1.getParent();
            View card2 = (View) carta2.getParent();

            if (carta1.getTag().equals(carta2.getTag())) {
                pares++;
                puntos += 10;

                card1.setBackgroundResource(R.drawable.bg_card_memorama_correct);
                card2.setBackgroundResource(R.drawable.bg_card_memorama_correct);

                carta1.setEnabled(false);
                carta2.setEnabled(false);

                if (pares == totalPares) {
                    finalizarJuego();
                }

            } else {
                puntos = Math.max(0, puntos - 2);

                carta1.setText("?");
                carta2.setText("?");

                card1.setBackgroundResource(R.drawable.bg_card_memorama);
                card2.setBackgroundResource(R.drawable.bg_card_memorama);
            }

            tvPuntos.setText("Puntos: " + puntos);
            reiniciarSeleccion();

        }, 800);
    }

    private void reiniciarSeleccion() {
        carta1 = null;
        carta2 = null;
        bloqueado = false;
    }

    private void finalizarJuego() {
        juegoTerminado = true;
        Administracion.sumarPuntosLogged(this, puntos);

        HistorialManager.registrarActividad(
                this,
                "Juego",
                "Memorama",
                "Completaste el memorama con " + puntos + " puntos.",
                puntos
        );

        new AlertDialog.Builder(this)
                .setTitle("¡Memorama completado!")
                .setMessage("Puntaje final: " + puntos + " puntos.\n\nSe agregaron a tu progreso.")
                .setCancelable(false)
                .setPositiveButton("Reiniciar", (dialog, which) -> iniciarJuego())
                .setNegativeButton("Salir", (dialog, which) -> finish())
                .show();
    }

    private void mostrarConfirmacionSalida() {
        if (juegoTerminado) {
            finish();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Salir del juego")
                .setMessage("¿Seguro que quieres salir? Tu puntaje de este intento no se guardará.")
                .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                .setNegativeButton("Cancelar", null)
                .show();
    }
}