package com.example.sena;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JuegoParejasActivity extends AppCompatActivity {

    static class PairItem {
        String key;
        String word;

        PairItem(String key, String word) {
            this.key = key;
            this.word = word;
        }
    }

    private abstract static class Item {
        String key;

        Item(String key) {
            this.key = key;
        }

        static class Image extends Item {
            Image(String key) {
                super(key);
            }
        }

        static class Word extends Item {
            String word;

            Word(String key, String word) {
                super(key);
                this.word = word;
            }
        }
    }

    private final Handler handler = new Handler(Looper.getMainLooper());

    private GridLayout grid;
    private TextView tvHint;
    private Button btnReiniciar;
    private Button btnRegresar;

    private View firstView = null;
    private String firstKey = null;

    private boolean lock = false;
    private boolean juegoTerminado = false;

    private int matched = 0;
    private int puntos = 0;
    private int intentos = 0;

    private final List<PairItem> pairs = new ArrayList<PairItem>() {{
        add(new PairItem("hola", "Hola"));
        add(new PairItem("bien", "Bien"));
        add(new PairItem("adios", "Adiós"));
        add(new PairItem("gracias", "Gracias"));
        add(new PairItem("perdon", "Perdón"));
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_parejas);

        inicializarVistas();
        configurarEventos();
        iniciar();
    }

    private void inicializarVistas() {
        grid = findViewById(R.id.gridPairs);
        tvHint = findViewById(R.id.tvHint);
        btnReiniciar = findViewById(R.id.btnReiniciar);
        btnRegresar = findViewById(R.id.btnRegresar);
    }

    private void configurarEventos() {
        if (btnReiniciar != null) {
            btnReiniciar.setOnClickListener(v -> confirmarReinicio());
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> mostrarConfirmacionSalida());
        }
    }

    private void iniciar() {
        matched = 0;
        puntos = 0;
        intentos = 0;
        lock = false;
        juegoTerminado = false;
        firstView = null;
        firstKey = null;

        if (tvHint != null) {
            tvHint.setText("Selecciona una imagen y luego su palabra");
        }

        List<Item> items = new ArrayList<>();

        for (PairItem p : pairs) {
            items.add(new Item.Image(p.key));
            items.add(new Item.Word(p.key, p.word));
        }

        Collections.shuffle(items);

        if (grid != null) {
            grid.removeAllViews();
            grid.setColumnCount(2);
        }

        for (Item item : items) {
            View view;

            if (item instanceof Item.Image) {
                view = buildImageCard(item.key);
            } else {
                Item.Word w = (Item.Word) item;
                view = buildWordCard(w.key, w.word);
            }

            view.setTag(item.key);
            view.setOnClickListener(v -> onTap(view, item.key));

            if (grid != null) {
                grid.addView(view);
            }
        }
    }

    private View buildImageCard(String key) {
        android.widget.LinearLayout card = crearBaseCard();

        ImageView img = new ImageView(this);
        int resId = getResources().getIdentifier(key, "drawable", getPackageName());

        img.setImageResource(resId != 0 ? resId : android.R.drawable.ic_menu_gallery);
        img.setScaleType(ImageView.ScaleType.FIT_CENTER);
        img.setAdjustViewBounds(true);
        img.setContentDescription("Imagen de " + key);

        android.widget.LinearLayout.LayoutParams imgParams =
                new android.widget.LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dp(70)
                );

        img.setLayoutParams(imgParams);

        TextView label = new TextView(this);
        label.setText("Imagen");
        label.setTextColor(Color.parseColor("#075985"));
        label.setTextSize(12);
        label.setGravity(Gravity.CENTER);
        label.setTypeface(null, android.graphics.Typeface.BOLD);
        label.setPadding(0, dp(6), 0, 0);

        card.addView(img);
        card.addView(label);

        return card;
    }

    private View buildWordCard(String key, String word) {
        android.widget.LinearLayout card = crearBaseCard();

        TextView badge = new TextView(this);
        badge.setWidth(dp(48));
        badge.setHeight(dp(48));
        badge.setGravity(Gravity.CENTER);
        badge.setText("LSM");
        badge.setTextColor(Color.WHITE);
        badge.setTextSize(11);
        badge.setTypeface(null, android.graphics.Typeface.BOLD);
        badge.setBackgroundResource(R.drawable.bg_icon_blue);

        TextView texto = new TextView(this);
        texto.setText(word);
        texto.setTextColor(Color.parseColor("#075985"));
        texto.setTextSize(18);
        texto.setGravity(Gravity.CENTER);
        texto.setTypeface(null, android.graphics.Typeface.BOLD);
        texto.setMaxLines(2);
        texto.setPadding(0, dp(8), 0, 0);

        card.addView(badge);
        card.addView(texto);

        return card;
    }

    private android.widget.LinearLayout crearBaseCard() {
        android.widget.LinearLayout card = new android.widget.LinearLayout(this);
        card.setOrientation(android.widget.LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(dp(10), dp(10), dp(10), dp(10));
        card.setBackgroundResource(R.drawable.bg_pair_card);
        card.setElevation(dp(4));
        card.setClickable(true);
        card.setFocusable(true);

        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = 0;
        params.height = dp(132);
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        params.setMargins(dp(6), dp(6), dp(6), dp(6));
        card.setLayoutParams(params);

        return card;
    }

    private void onTap(View view, String key) {
        if (lock || juegoTerminado) return;
        if (view == null || !view.isEnabled()) return;

        if (firstView == null) {
            firstView = view;
            firstKey = key;
            marcarSeleccionada(view);

            if (tvHint != null) {
                tvHint.setText("Ahora selecciona su pareja");
            }

            return;
        }

        if (view == firstView) return;

        lock = true;
        intentos++;

        boolean ok = firstKey != null && firstKey.equals(key);

        if (ok) {
            manejarParejaCorrecta(view);
        } else {
            manejarParejaIncorrecta(view);
        }
    }

    private void manejarParejaCorrecta(View secondView) {
        puntos += 10;
        matched += 2;

        marcarCorrecta(firstView);
        marcarCorrecta(secondView);

        if (tvHint != null) {
            tvHint.setText("¡Correcto! Sigue encontrando parejas");
        }

        handler.postDelayed(() -> {
            firstView.setEnabled(false);
            secondView.setEnabled(false);

            firstView.setAlpha(0.65f);
            secondView.setAlpha(0.65f);

            limpiarSeleccion();

            if (matched == pairs.size() * 2) {
                finalizarJuego();
            }
        }, 450);
    }

    private void manejarParejaIncorrecta(View secondView) {
        puntos = Math.max(0, puntos - 3);

        marcarIncorrecta(firstView);
        marcarIncorrecta(secondView);

        if (tvHint != null) {
            tvHint.setText("No es pareja, intenta otra vez");
        }

        handler.postDelayed(() -> {
            restaurarNormal(firstView);
            restaurarNormal(secondView);
            limpiarSeleccion();
        }, 650);
    }

    private void limpiarSeleccion() {
        firstView = null;
        firstKey = null;
        lock = false;
    }

    private void finalizarJuego() {
        juegoTerminado = true;

        Administracion.sumarPuntosLogged(this, puntos);

        HistorialManager.registrarActividad(
                this,
                "Juego",
                "Encuentra las parejas",
                "Completaste el juego de parejas con " + puntos + " puntos en " + intentos + " intentos.",
                puntos
        );

        new AlertDialog.Builder(this)
                .setTitle("¡Juego completado!")
                .setMessage("Encontraste todas las parejas.\n\nPuntos ganados: " + puntos + "\nIntentos: " + intentos)
                .setCancelable(false)
                .setPositiveButton("Reiniciar", (dialog, which) -> iniciar())
                .setNegativeButton("Salir", (dialog, which) -> finish())
                .show();
    }

    private void confirmarReinicio() {
        new AlertDialog.Builder(this)
                .setTitle("Reiniciar juego")
                .setMessage("¿Quieres reiniciar el juego de parejas?")
                .setPositiveButton("Sí, reiniciar", (dialog, which) -> iniciar())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void mostrarConfirmacionSalida() {
        if (juegoTerminado) {
            finish();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Salir del juego")
                .setMessage("¿Seguro que quieres regresar? Tu avance de esta partida no se guardará.")
                .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void marcarSeleccionada(View view) {
        if (view == null) return;

        view.setAlpha(0.85f);
        view.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#BAE6FD")));
    }

    private void marcarCorrecta(View view) {
        if (view == null) return;

        view.setAlpha(1f);
        view.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#BBF7D0")));
    }

    private void marcarIncorrecta(View view) {
        if (view == null) return;

        view.setAlpha(1f);
        view.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FECACA")));
    }

    private void restaurarNormal(View view) {
        if (view == null) return;

        view.setAlpha(1f);
        view.setBackgroundTintList(null);
        view.setBackgroundResource(R.drawable.bg_pair_card);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}