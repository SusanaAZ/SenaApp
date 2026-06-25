package com.example.sena;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

public class SeniaDialog extends Dialog {

    private final Senia senia;

    public SeniaDialog(@NonNull Context context, Senia senia) {
        super(context);
        this.senia = senia;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_senia);

        TextView txtPalabra = findViewById(R.id.txtPalabra);
        ImageView imgSenia = findViewById(R.id.imgSenia);
        Button btnCerrar = findViewById(R.id.btnCerrar);

        pintarContenido(txtPalabra, imgSenia);

        if (btnCerrar != null) {
            btnCerrar.setOnClickListener(v -> dismiss());
        }

        ajustarVentana();
    }

    private void pintarContenido(TextView txtPalabra, ImageView imgSenia) {
        String palabra = "Seña";

        if (senia != null && !TextUtils.isEmpty(senia.getPalabra())) {
            palabra = senia.getPalabra();
        }

        if (txtPalabra != null) {
            txtPalabra.setText(palabra);
        }

        if (imgSenia != null) {
            if (senia != null && senia.tieneImagen()) {
                imgSenia.setImageResource(senia.getImagenResId());
            } else {
                imgSenia.setImageResource(android.R.drawable.ic_menu_gallery);
            }

            imgSenia.setContentDescription("Imagen de " + palabra);
        }
    }

    private void ajustarVentana() {
        Window window = getWindow();

        if (window == null) {
            return;
        }

        window.setBackgroundDrawableResource(android.R.color.transparent);

        WindowManager.LayoutParams params = new WindowManager.LayoutParams();
        params.copyFrom(window.getAttributes());

        params.width = (int) (getContext().getResources().getDisplayMetrics().widthPixels * 0.90);
        params.height = WindowManager.LayoutParams.WRAP_CONTENT;

        window.setAttributes(params);
    }
}