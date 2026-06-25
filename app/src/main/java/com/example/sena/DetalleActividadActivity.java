package com.example.sena;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleActividadActivity extends BaseActivity {

    private TextView tvTituloDetalleActividad;
    private TextView tvTipoDetalleActividad;
    private TextView tvFechaDetalleActividad;
    private TextView tvPuntosDetalleActividad;
    private TextView tvDescripcionDetalleActividad;
    private Button btnRegresarDetalleActividad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_actividad);
        setupGlobalChatButton();

        inicializarVistas();
        cargarDatos();
        configurarEventos();
    }

    private void inicializarVistas() {
        tvTituloDetalleActividad = findViewById(R.id.tvTituloDetalleActividad);
        tvTipoDetalleActividad = findViewById(R.id.tvTipoDetalleActividad);
        tvFechaDetalleActividad = findViewById(R.id.tvFechaDetalleActividad);
        tvPuntosDetalleActividad = findViewById(R.id.tvPuntosDetalleActividad);
        tvDescripcionDetalleActividad = findViewById(R.id.tvDescripcionDetalleActividad);
        btnRegresarDetalleActividad = findViewById(R.id.btnRegresarDetalleActividad);
    }

    private void cargarDatos() {
        String titulo = getIntent().getStringExtra("TITULO");
        String tipo = getIntent().getStringExtra("TIPO");
        String fecha = getIntent().getStringExtra("FECHA");
        String descripcion = getIntent().getStringExtra("DESCRIPCION");
        int puntos = getIntent().getIntExtra("PUNTOS", 0);

        if (TextUtils.isEmpty(titulo)) titulo = "Actividad";
        if (TextUtils.isEmpty(tipo)) tipo = "Historial";
        if (TextUtils.isEmpty(fecha)) fecha = "Sin fecha";
        if (TextUtils.isEmpty(descripcion)) descripcion = "Actividad registrada en SENA.";

        if (tvTituloDetalleActividad != null) {
            tvTituloDetalleActividad.setText(titulo);
        }

        if (tvTipoDetalleActividad != null) {
            tvTipoDetalleActividad.setText(tipo);
        }

        if (tvFechaDetalleActividad != null) {
            tvFechaDetalleActividad.setText(fecha);
        }

        if (tvDescripcionDetalleActividad != null) {
            tvDescripcionDetalleActividad.setText(descripcion);
        }

        if (tvPuntosDetalleActividad != null) {
            tvPuntosDetalleActividad.setText("+" + puntos + " puntos");
        }
    }

    private void configurarEventos() {
        if (btnRegresarDetalleActividad != null) {
            btnRegresarDetalleActividad.setOnClickListener(v -> finish());
        }
    }
}