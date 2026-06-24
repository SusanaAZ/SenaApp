package com.example.sena;

import android.os.Bundle;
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

        if (titulo == null || titulo.trim().isEmpty()) titulo = "Actividad";
        if (tipo == null || tipo.trim().isEmpty()) tipo = "Historial";
        if (fecha == null || fecha.trim().isEmpty()) fecha = "Sin fecha";
        if (descripcion == null || descripcion.trim().isEmpty()) descripcion = "Actividad registrada en SENA.";

        tvTituloDetalleActividad.setText(titulo);
        tvTipoDetalleActividad.setText(tipo);
        tvFechaDetalleActividad.setText(fecha);
        tvDescripcionDetalleActividad.setText(descripcion);
        tvPuntosDetalleActividad.setText("+" + puntos + " puntos");
    }

    private void configurarEventos() {
        btnRegresarDetalleActividad.setOnClickListener(v -> finish());
    }
}