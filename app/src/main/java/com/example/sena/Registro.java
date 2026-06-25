package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sena.api.ApiClient;
import com.example.sena.api.AuthApi;
import com.example.sena.dto.LoginResponse;
import com.example.sena.dto.RegistroRequest;
import com.google.android.material.button.MaterialButton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Registro extends AppCompatActivity {

    private EditText etCorreo;
    private EditText etUsuario;
    private EditText etContrasenaReg;

    private MaterialButton btnCrearCuenta;
    private MaterialButton btnRegresar;

    private AuthApi authApi;
    private SesionManager sesionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        authApi = ApiClient.getRetrofit().create(AuthApi.class);
        sesionManager = new SesionManager(this);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        etCorreo = findViewById(R.id.etCorreo);
        etUsuario = findViewById(R.id.etUsuario);
        etContrasenaReg = findViewById(R.id.etContrasenaReg);

        btnCrearCuenta = findViewById(R.id.btnCrearCuenta);
        btnRegresar = findViewById(R.id.btnRegresar);
    }

    private void configurarEventos() {
        btnCrearCuenta.setOnClickListener(v -> crearCuenta());
        btnRegresar.setOnClickListener(v -> regresarInicio());
    }

    private void crearCuenta() {
        limpiarErrores();

        String correo = obtenerTexto(etCorreo);
        String usuario = obtenerTexto(etUsuario);
        String pass = obtenerTexto(etContrasenaReg);

        if (TextUtils.isEmpty(correo)) {
            etCorreo.setError("Ingresa tu correo");
            etCorreo.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Correo inválido");
            etCorreo.requestFocus();
            Toast.makeText(this, "Correo inválido.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(usuario)) {
            etUsuario.setError("Ingresa un usuario");
            etUsuario.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(pass)) {
            etContrasenaReg.setError("Ingresa una contraseña");
            etContrasenaReg.requestFocus();
            return;
        }

        if (pass.length() < 6) {
            etContrasenaReg.setError("Usa mínimo 6 caracteres");
            etContrasenaReg.requestFocus();
            Toast.makeText(this, "La contraseña debe tener mínimo 6 caracteres.", Toast.LENGTH_SHORT).show();
            return;
        }

        btnCrearCuenta.setEnabled(false);
        btnCrearCuenta.setText("Creando...");

        RegistroRequest request = new RegistroRequest(
                usuario,
                usuario,
                correo,
                pass
        );

        authApi.registrar(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                btnCrearCuenta.setEnabled(true);
                btnCrearCuenta.setText("Crear cuenta");

                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse loginResponse = response.body();

                    if (loginResponse.getUsuario() == null || loginResponse.getToken() == null) {
                        Toast.makeText(Registro.this, "Respuesta inválida del servidor", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    sesionManager.guardarSesion(
                            loginResponse.getToken(),
                            loginResponse.getUsuario().getId(),
                            loginResponse.getUsuario().getNombre(),
                            loginResponse.getUsuario().getUsername(),
                            loginResponse.getUsuario().getCorreo()
                    );

                    Toast.makeText(
                            Registro.this,
                            "Cuenta creada. Bienvenido " + loginResponse.getUsuario().getUsername(),
                            Toast.LENGTH_SHORT
                    ).show();

                    irAInicio();
                } else {
                    Toast.makeText(Registro.this, "No se pudo crear la cuenta. Revisa si el usuario o correo ya existen.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                btnCrearCuenta.setEnabled(true);
                btnCrearCuenta.setText("Crear cuenta");

                Toast.makeText(
                        Registro.this,
                        "No se pudo conectar con el servidor",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private void irAInicio() {
        Intent intent = new Intent(this, Inicio.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void regresarInicio() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private boolean abrirPrimeraPantallaDisponible(String... nombresClases) {
        for (String nombreClase : nombresClases) {
            try {
                Class<?> clase = Class.forName(nombreClase);
                Intent intent = new Intent(this, clase);
                startActivity(intent);
                finish();
                return true;
            } catch (ClassNotFoundException ignored) {
                // Probamos con el siguiente nombre.
            } catch (Exception e) {
                Toast.makeText(this, "No se pudo abrir la pantalla", Toast.LENGTH_SHORT).show();
                return false;
            }
        }

        return false;
    }

    private String obtenerTexto(EditText editText) {
        if (editText == null || editText.getText() == null) {
            return "";
        }

        return editText.getText().toString().trim();
    }

    private void limpiarErrores() {
        if (etCorreo != null) {
            etCorreo.setError(null);
        }

        if (etUsuario != null) {
            etUsuario.setError(null);
        }

        if (etContrasenaReg != null) {
            etContrasenaReg.setError(null);
        }
    }
}