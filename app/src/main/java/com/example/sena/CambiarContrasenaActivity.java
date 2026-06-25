package com.example.sena;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sena.api.ApiClient;
import com.example.sena.api.AuthApi;
import com.example.sena.dto.CambiarPasswordRequest;
import com.example.sena.dto.MensajeResponse;
import com.google.android.material.textfield.TextInputEditText;

<<<<<<< HEAD
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CambiarContrasenaActivity extends AppCompatActivity {
=======
public class CambiarContrasenaActivity extends BaseActivity {
>>>>>>> 495f3f61330dc4d3f3428bb3373c8aeebdb4c7e4

    private TextInputEditText etContrasenaActual;
    private TextInputEditText etNuevaContrasena;
    private TextInputEditText etConfirmarContrasena;

    private Button btnGuardarContrasena;
    private Button btnRegresarContrasena;

    private SesionManager sesionManager;
    private AuthApi authApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambiar_contrasena);

        sesionManager = new SesionManager(this);
        authApi = ApiClient.getRetrofit().create(AuthApi.class);

        inicializarVistas();

        if (!validarSesion()) {
            return;
        }

        configurarEventos();
    }

    private void inicializarVistas() {
        etContrasenaActual = findViewById(R.id.etContrasenaActual);
        etNuevaContrasena = findViewById(R.id.etNuevaContrasena);
        etConfirmarContrasena = findViewById(R.id.etConfirmarContrasena);

        btnGuardarContrasena = findViewById(R.id.btnGuardarContrasena);
        btnRegresarContrasena = findViewById(R.id.btnRegresarContrasena);
    }

    private boolean validarSesion() {
        if (!sesionManager.haySesion()) {
            Toast.makeText(this, "Inicia sesión para cambiar tu contraseña", Toast.LENGTH_SHORT).show();
            finish();
            return false;
        }

        return true;
    }

    private void configurarEventos() {
        if (btnGuardarContrasena != null) {
            btnGuardarContrasena.setOnClickListener(v -> cambiarContrasena());
        }

        if (btnRegresarContrasena != null) {
            btnRegresarContrasena.setOnClickListener(v -> finish());
        }
    }

    private void cambiarContrasena() {
        limpiarErrores();

        String actual = obtenerTexto(etContrasenaActual);
        String nueva = obtenerTexto(etNuevaContrasena);
        String confirmar = obtenerTexto(etConfirmarContrasena);

        if (TextUtils.isEmpty(actual)) {
            etContrasenaActual.setError("Ingresa tu contraseña actual");
            etContrasenaActual.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(nueva)) {
            etNuevaContrasena.setError("Ingresa la nueva contraseña");
            etNuevaContrasena.requestFocus();
            return;
        }

        if (nueva.length() < 6) {
            etNuevaContrasena.setError("Usa mínimo 6 caracteres");
            etNuevaContrasena.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(confirmar)) {
            etConfirmarContrasena.setError("Confirma la nueva contraseña");
            etConfirmarContrasena.requestFocus();
            return;
        }

        if (!nueva.equals(confirmar)) {
            etConfirmarContrasena.setError("Las contraseñas no coinciden");
            etConfirmarContrasena.requestFocus();
            return;
        }

        enviarCambioPassword(actual, nueva, confirmar);
    }

    private void enviarCambioPassword(String actual, String nueva, String confirmar) {
        if (btnGuardarContrasena != null) {
            btnGuardarContrasena.setEnabled(false);
            btnGuardarContrasena.setText("Guardando...");
        }

        CambiarPasswordRequest request = new CambiarPasswordRequest(actual, nueva, confirmar);

        authApi.cambiarPassword(sesionManager.getBearerToken(), request)
                .enqueue(new Callback<MensajeResponse>() {
                    @Override
                    public void onResponse(Call<MensajeResponse> call, Response<MensajeResponse> response) {
                        restaurarBoton();

                        if (response.isSuccessful()) {
                            Toast.makeText(
                                    CambiarContrasenaActivity.this,
                                    "Contraseña actualizada",
                                    Toast.LENGTH_SHORT
                            ).show();
                            finish();
                            return;
                        }

                        manejarError(response.code());
                    }

                    @Override
                    public void onFailure(Call<MensajeResponse> call, Throwable t) {
                        restaurarBoton();

                        Toast.makeText(
                                CambiarContrasenaActivity.this,
                                "Error de conexión con el servidor",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });
    }

    private void manejarError(int code) {
        if (code == 401) {
            Toast.makeText(this, "Sesión inválida. Inicia sesión nuevamente.", Toast.LENGTH_LONG).show();
            return;
        }

        if (code == 500) {
            Toast.makeText(this, "No se pudo cambiar la contraseña. Revisa los datos.", Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this, "No se pudo cambiar la contraseña. Código: " + code, Toast.LENGTH_LONG).show();
    }

    private void restaurarBoton() {
        if (btnGuardarContrasena != null) {
            btnGuardarContrasena.setEnabled(true);
            btnGuardarContrasena.setText("Guardar contraseña");
        }
    }

    private String obtenerTexto(TextInputEditText editText) {
        if (editText == null || editText.getText() == null) return "";
        return editText.getText().toString().trim();
    }

    private void limpiarErrores() {
        if (etContrasenaActual != null) etContrasenaActual.setError(null);
        if (etNuevaContrasena != null) etNuevaContrasena.setError(null);
        if (etConfirmarContrasena != null) etConfirmarContrasena.setError(null);
    }
}