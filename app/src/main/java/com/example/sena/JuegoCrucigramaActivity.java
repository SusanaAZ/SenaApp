package com.example.sena;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.text.InputFilter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class JuegoCrucigramaActivity extends AppCompatActivity {

    private EditText c1;
    private EditText c2;
    private EditText c3;
    private EditText c4;
    private EditText c5;
    private EditText c6;
    private EditText c7;
    private EditText c8;

    private TextView tvPuntos;
    private Button btnVerificar;
    private Button btnSalir;

    private int puntos = 0;
    private boolean resultadoGuardado = false;
    private SesionManager sesionManager;

    private final String[] respuestas = {
            "A", "B", "C", "D", "E", "F", "G", "H"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sesionManager = new SesionManager(this);

        if (!validarAccesoPremium()) {
            return;
        }

        setContentView(R.layout.activity_juego_crucigrama);

        inicializarVistas();
        configurarCeldas();
        configurarEventos();
    }

    private boolean validarAccesoPremium() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para jugar Crucigrama", Toast.LENGTH_SHORT).show();
            finish();
            return false;
        }

        if (!PremiumManager.esPremium(this)) {
            Toast.makeText(this, "Crucigrama forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, PremiumActivity.class));
            finish();
            return false;
        }

        return true;
    }

    private void inicializarVistas() {
        tvPuntos = findViewById(R.id.tvPuntos);

        c1 = findViewById(R.id.c1);
        c2 = findViewById(R.id.c2);
        c3 = findViewById(R.id.c3);
        c4 = findViewById(R.id.c4);
        c5 = findViewById(R.id.c5);
        c6 = findViewById(R.id.c6);
        c7 = findViewById(R.id.c7);
        c8 = findViewById(R.id.c8);

        btnVerificar = findViewById(R.id.btnVerificar);
        btnSalir = findViewById(R.id.btnSalir);

        tvPuntos.setText("Puntos: 0");
    }

    private void configurarCeldas() {
        for (EditText celda : obtenerCeldas()) {
            if (celda == null) continue;

            celda.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
            celda.setAllCaps(true);
            celda.setTextColor(Color.parseColor("#075985"));
            celda.setTextAlignment(EditText.TEXT_ALIGNMENT_CENTER);
            celda.setBackgroundResource(R.drawable.bg_cell_crossword);
            celda.setBackgroundTintList(null);
        }
    }

    private void configurarEventos() {
        btnVerificar.setOnClickListener(v -> verificar());
        btnSalir.setOnClickListener(v -> mostrarConfirmacionSalida());
    }

    private void verificar() {
        puntos = 0;

        EditText[] celdas = obtenerCeldas();

        for (int i = 0; i < celdas.length; i++) {
            puntos += comprobar(celdas[i], respuestas[i]);
        }

        tvPuntos.setText("Puntos: " + puntos);

        if (!resultadoGuardado) {
            int puntosGanados = puntos * 5;

            ProgresoBackendHelper.sumarPuntos(
                    this,
                    puntosGanados,
                    "Juego Premium",
                    "Crucigrama",
                    "Verificaste el crucigrama con " + puntos + " de " + respuestas.length + " respuestas correctas."
            );

            resultadoGuardado = true;
        }

        if (puntos == respuestas.length) {
            new AlertDialog.Builder(this)
                    .setTitle("¡Crucigrama completado!")
                    .setMessage("Resultado: " + puntos + " / " + respuestas.length + "\n\nGanaste +" + (puntos * 5) + " puntos.")
                    .setPositiveButton("Salir", (dialog, which) -> finish())
                    .setNegativeButton("Reintentar", (dialog, which) -> reiniciar())
                    .show();
        } else {
            Toast.makeText(
                    this,
                    "Resultado: " + puntos + " / " + respuestas.length,
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private int comprobar(EditText celda, String correcta) {
        if (celda == null) return 0;

        String respuesta = celda.getText().toString().trim().toUpperCase();

        if (respuesta.equals(correcta)) {
            marcarCorrecta(celda);
            return 1;
        } else {
            marcarIncorrecta(celda);
            return 0;
        }
    }

    private void marcarCorrecta(EditText celda) {
        celda.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#16A34A")));
        celda.setTextColor(Color.WHITE);
    }

    private void marcarIncorrecta(EditText celda) {
        celda.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#DC2626")));
        celda.setTextColor(Color.WHITE);
    }

    private void reiniciar() {
        puntos = 0;
        resultadoGuardado = false;
        tvPuntos.setText("Puntos: 0");

        for (EditText celda : obtenerCeldas()) {
            if (celda == null) continue;

            celda.setText("");
            celda.setBackgroundResource(R.drawable.bg_cell_crossword);
            celda.setBackgroundTintList(null);
            celda.setTextColor(Color.parseColor("#075985"));
        }
    }

    private EditText[] obtenerCeldas() {
        return new EditText[]{
                c1, c2, c3, c4, c5, c6, c7, c8
        };
    }

    private void mostrarConfirmacionSalida() {
        new AlertDialog.Builder(this)
                .setTitle("Salir del juego")
                .setMessage("¿Seguro que quieres salir del crucigrama?")
                .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                .setNegativeButton("Cancelar", null)
                .show();
    }
}