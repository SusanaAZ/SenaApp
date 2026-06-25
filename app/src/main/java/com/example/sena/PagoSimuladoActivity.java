package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sena.api.ApiClient;
import com.example.sena.api.PremiumApi;
import com.example.sena.dto.PremiumRequest;
import com.example.sena.dto.PremiumResponse;
import com.google.android.material.textfield.TextInputEditText;

<<<<<<< HEAD
import java.util.Calendar;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PagoSimuladoActivity extends AppCompatActivity {
=======
public class PagoSimuladoActivity extends BaseActivity {
>>>>>>> 495f3f61330dc4d3f3428bb3373c8aeebdb4c7e4

    private TextInputEditText etNombreTitular;
    private TextInputEditText etNumeroTarjeta;
    private TextInputEditText etFechaTarjeta;
    private TextInputEditText etCvv;

    private Button btnConfirmarPago;
    private Button btnCancelarPago;

    private SesionManager sesionManager;
    private PremiumApi premiumApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago_simulado);
        setupGlobalChatButton();

        sesionManager = new SesionManager(this);
        premiumApi = ApiClient.getRetrofit().create(PremiumApi.class);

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
        if (btnConfirmarPago != null) {
            btnConfirmarPago.setOnClickListener(v -> confirmarPago());
        }

        if (btnCancelarPago != null) {
            btnCancelarPago.setOnClickListener(v -> finish());
        }
    }

    private void confirmarPago() {
        limpiarErrores();

        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para activar Premium", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, InicioSesion.class));
            finish();
            return;
        }

        String nombre = obtenerTexto(etNombreTitular);
        String tarjeta = limpiarTarjeta(obtenerTexto(etNumeroTarjeta));
        String fecha = obtenerTexto(etFechaTarjeta);
        String cvv = obtenerTexto(etCvv);

        if (TextUtils.isEmpty(nombre)) {
            etNombreTitular.setError("Ingresa el nombre del titular");
            etNombreTitular.requestFocus();
            return;
        }

        if (!tarjetaValida(tarjeta)) {
            etNumeroTarjeta.setError("Tarjeta inválida");
            etNumeroTarjeta.requestFocus();
            return;
        }

        if (!fechaValida(fecha)) {
            etFechaTarjeta.setError("Usa MM/AA y una fecha vigente");
            etFechaTarjeta.requestFocus();
            return;
        }

        if (!cvvValido(cvv)) {
            etCvv.setError("Ingresa 3 dígitos");
            etCvv.requestFocus();
            return;
        }

        activarPremiumBackend(nombre, tarjeta);
    }

    private void activarPremiumBackend(String nombre, String tarjeta) {
        if (btnConfirmarPago != null) {
            btnConfirmarPago.setEnabled(false);
            btnConfirmarPago.setText("Procesando...");
        }

        String token = sesionManager.getBearerToken();

        if (TextUtils.isEmpty(token)) {
            restaurarBotonPago();
            Toast.makeText(this, "Sesión inválida. Inicia sesión otra vez.", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, InicioSesion.class));
            finish();
            return;
        }

        String ultimos4 = tarjeta.substring(tarjeta.length() - 4);
        String marca = obtenerMarcaTarjeta(tarjeta);

        PremiumRequest request = new PremiumRequest(nombre, ultimos4, marca);

        premiumApi.activarPremium(token, request)
                .enqueue(new Callback<PremiumResponse>() {
                    @Override
                    public void onResponse(Call<PremiumResponse> call, Response<PremiumResponse> response) {
                        restaurarBotonPago();

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isPremium()) {

                            PremiumManager.activarPremium(PagoSimuladoActivity.this);

                            Toast.makeText(
                                    PagoSimuladoActivity.this,
                                    "Premium activado",
                                    Toast.LENGTH_SHORT
                            ).show();

                            Intent intent = new Intent(PagoSimuladoActivity.this, PagoExitosoActivity.class);
                            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                            finish();
                            return;
                        }

                        mostrarErrorBackend(response);
                    }

                    @Override
                    public void onFailure(Call<PremiumResponse> call, Throwable t) {
                        restaurarBotonPago();

                        String mensaje = "Error de conexión con el servidor";

                        if (t != null && !TextUtils.isEmpty(t.getMessage())) {
                            mensaje = mensaje + ": " + t.getMessage();
                        }

                        Toast.makeText(
                                PagoSimuladoActivity.this,
                                mensaje,
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }

    private void mostrarErrorBackend(Response<PremiumResponse> response) {
        String mensaje = "No se pudo activar Premium";

        if (response != null) {
            int codigo = response.code();
            mensaje = mensaje + " · Código: " + codigo;

            if (codigo == 401) {
                mensaje = "Tu sesión expiró. Inicia sesión otra vez. Código: 401";
            } else if (codigo == 403) {
                mensaje = "No tienes permiso para activar Premium. Código: 403";
            } else if (codigo == 404) {
                mensaje = "Endpoint o usuario no encontrado. Código: 404";
            } else if (codigo == 500) {
                mensaje = "Error interno del backend. Código: 500";
            }
        }

        Toast.makeText(
                PagoSimuladoActivity.this,
                mensaje,
                Toast.LENGTH_LONG
        ).show();
    }

    private void restaurarBotonPago() {
        if (btnConfirmarPago != null) {
            btnConfirmarPago.setEnabled(true);
            btnConfirmarPago.setText("Confirmar pago");
        }
    }

    private String obtenerTexto(TextInputEditText editText) {
        if (editText == null || editText.getText() == null) {
            return "";
        }

        return editText.getText().toString().trim();
    }

    private String limpiarTarjeta(String tarjeta) {
        if (tarjeta == null) return "";
        return tarjeta.replace(" ", "").replace("-", "").trim();
    }

    private boolean tarjetaValida(String tarjeta) {
        if (TextUtils.isEmpty(tarjeta) || !tarjeta.matches("\\d{16}")) {
            return false;
        }

        return pasaAlgoritmoLuhn(tarjeta);
    }

    private boolean pasaAlgoritmoLuhn(String numero) {
        int suma = 0;
        boolean duplicar = false;

        for (int i = numero.length() - 1; i >= 0; i--) {
            int digito = Character.getNumericValue(numero.charAt(i));

            if (duplicar) {
                digito *= 2;

                if (digito > 9) {
                    digito -= 9;
                }
            }

            suma += digito;
            duplicar = !duplicar;
        }

        return suma % 10 == 0;
    }

    private boolean fechaValida(String fecha) {
        if (TextUtils.isEmpty(fecha) || !fecha.matches("(0[1-9]|1[0-2])/\\d{2}")) {
            return false;
        }

        String[] partes = fecha.split("/");
        int mes = Integer.parseInt(partes[0]);
        int anio = 2000 + Integer.parseInt(partes[1]);

        Calendar ahora = Calendar.getInstance();
        int mesActual = ahora.get(Calendar.MONTH) + 1;
        int anioActual = ahora.get(Calendar.YEAR);

        return anio > anioActual || (anio == anioActual && mes >= mesActual);
    }

    private boolean cvvValido(String cvv) {
        return !TextUtils.isEmpty(cvv) && cvv.matches("\\d{3}");
    }

    private String obtenerMarcaTarjeta(String tarjeta) {
        if (tarjeta.startsWith("4")) {
            return "Visa";
        }

        if (tarjeta.startsWith("5")) {
            return "Mastercard";
        }

        return "Tarjeta";
    }

    private void limpiarErrores() {
        if (etNombreTitular != null) etNombreTitular.setError(null);
        if (etNumeroTarjeta != null) etNumeroTarjeta.setError(null);
        if (etFechaTarjeta != null) etFechaTarjeta.setError(null);
        if (etCvv != null) etCvv.setError(null);
    }
}