package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class PagoSimuladoActivity extends BaseActivity {

    private TextInputEditText etNombreTitular;
    private TextInputEditText etNumeroTarjeta;
    private TextInputEditText etFechaTarjeta;
    private TextInputEditText etCvv;

    private Button btnConfirmarPago;
    private Button btnCancelarPago;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago_simulado);
        setupGlobalChatButton();

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        etNombreTitular = findViewById(R.id.etNombreTitular);
        etNumeroTarjeta = findViewById(R.id.etNumeroTarjeta);
        etFechaTarjeta = findViewById(R.id.etFechaTarjeta);
        etCvv = findViewById(R.id.etCvv);

        btnConfirmarPago = findViewById(R.id.btnConfirmarPago);
        btnCancelarPago = findViewById(R.id.btnCancelarPago);
    }

    private void configurarEventos() {
        btnConfirmarPago.setOnClickListener(v -> confirmarPago());
        btnCancelarPago.setOnClickListener(v -> finish());
    }

    private void confirmarPago() {
        limpiarErrores();

        String nombre = obtenerTexto(etNombreTitular);
        String tarjeta = obtenerTexto(etNumeroTarjeta);
        String fecha = obtenerTexto(etFechaTarjeta);
        String cvv = obtenerTexto(etCvv);

        if (TextUtils.isEmpty(nombre)) {
            etNombreTitular.setError("Ingresa el nombre del titular");
            etNombreTitular.requestFocus();
            return;
        }

        if (!tarjetaValida(tarjeta)) {
            etNumeroTarjeta.setError("Ingresa 16 dígitos");
            etNumeroTarjeta.requestFocus();
            return;
        }

        if (!fechaValida(fecha)) {
            etFechaTarjeta.setError("Usa formato MM/AA");
            etFechaTarjeta.requestFocus();
            return;
        }

        if (!cvvValido(cvv)) {
            etCvv.setError("Ingresa 3 dígitos");
            etCvv.requestFocus();
            return;
        }

        if (!AdminSesiones.isLoggedIn(this)) {
            Toast.makeText(this, "Inicia sesión para activar Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, InicioSesion.class));
            return;
        }

        PremiumManager.activarPremium(this);

        Toast.makeText(this, "Premium activado", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, PagoExitosoActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    private String obtenerTexto(TextInputEditText editText) {
        if (editText == null || editText.getText() == null) {
            return "";
        }

        return editText.getText().toString().trim();
    }

    private boolean tarjetaValida(String tarjeta) {
        return !TextUtils.isEmpty(tarjeta) && tarjeta.matches("\\d{16}");
    }

    private boolean fechaValida(String fecha) {
        if (TextUtils.isEmpty(fecha)) return false;

        return fecha.matches("(0[1-9]|1[0-2])/\\d{2}");
    }

    private boolean cvvValido(String cvv) {
        return !TextUtils.isEmpty(cvv) && cvv.matches("\\d{3}");
    }

    private void limpiarErrores() {
        if (etNombreTitular != null) etNombreTitular.setError(null);
        if (etNumeroTarjeta != null) etNumeroTarjeta.setError(null);
        if (etFechaTarjeta != null) etFechaTarjeta.setError(null);
        if (etCvv != null) etCvv.setError(null);
    }
}