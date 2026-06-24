package com.example.sena;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleContenidoActivity extends BaseActivity {

    private TextView tvTitulo;
    private ImageView ivSena;
    private TextView tvDescripcion;
    private Button btnRegresar;

    private String titulo;
    private String descripcion;
    private String imgName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_contenido);
        setupGlobalChatButton();

        inicializarVistas();
        recibirDatos();
        pintarDatos();
        configurarEventos();
        registrarVistaComoPractica();
    }

    private void inicializarVistas() {
        tvTitulo = findViewById(R.id.tvTituloDetalle);
        ivSena = findViewById(R.id.ivSenaDetalle);
        tvDescripcion = findViewById(R.id.tvDescripcionDetalle);
        btnRegresar = findViewById(R.id.btnRegresarDetalle);
    }

    private void recibirDatos() {
        titulo = getIntent().getStringExtra("TITULO");
        descripcion = getIntent().getStringExtra("DESCRIPCION");
        imgName = getIntent().getStringExtra("IMAGEN_RES");

        if (TextUtils.isEmpty(titulo)) {
            titulo = "Detalle";
        }

        if (TextUtils.isEmpty(descripcion)) {
            descripcion = "Observa la imagen de la seña y practica la posición de la mano con calma.";
        }
    }

    private void pintarDatos() {
        if (tvTitulo != null) {
            tvTitulo.setText(titulo);
        }

        if (tvDescripcion != null) {
            tvDescripcion.setText(descripcion);
        }

        cargarImagen();
    }

    private void cargarImagen() {
        if (ivSena == null) return;

        int placeholder = android.R.drawable.ic_menu_gallery;

        if (TextUtils.isEmpty(imgName)) {
            ivSena.setImageResource(placeholder);
            ivSena.setContentDescription("Imagen no disponible");
            return;
        }

        String nombreLimpio = limpiarNombreDrawable(imgName);

        int resId = getResources().getIdentifier(
                nombreLimpio,
                "drawable",
                getPackageName()
        );

        if (resId != 0) {
            ivSena.setImageResource(resId);
            ivSena.setContentDescription("Seña de " + titulo);
        } else {
            ivSena.setImageResource(placeholder);
            ivSena.setContentDescription("Imagen no encontrada para " + titulo);
        }
    }

    private String limpiarNombreDrawable(String nombre) {
        if (nombre == null) return "";

        String limpio = nombre.trim();

        if (limpio.contains(".")) {
            limpio = limpio.substring(0, limpio.lastIndexOf("."));
        }

        limpio = limpio
                .toLowerCase()
                .replace(" ", "_")
                .replace("-", "_");

        return limpio;
    }

    private void configurarEventos() {
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }
    }

    private void registrarVistaComoPractica() {
        /*
         * Esto suma un pequeño avance cuando el usuario abre un contenido.
         * Si después sientes que suma demasiado, podemos quitarlo o cambiarlo
         * para que solo sume al completar una lección completa.
         */
        if (AdminSesiones.isLoggedIn(this)) {
            Administracion.sumarPuntosLogged(this, 2);
        }
    }
}