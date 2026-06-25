package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sena.api.ApiClient;
import com.example.sena.api.AuthApi;
import com.example.sena.dto.LoginRequest;
import com.example.sena.dto.LoginResponse;
import com.google.android.material.button.MaterialButton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InicioSesion extends AppCompatActivity {

    private EditText etUsuarioLogin;
    private EditText etContrasenaLogin;

    private MaterialButton btnEntrar;
    private MaterialButton btnRegresar;

    private AuthApi authApi;
    private SesionManager sesionManager;
    private boolean loginEnProceso = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_sesion);

        authApi = ApiClient.getRetrofit().create(AuthApi.class);
        sesionManager = new SesionManager(this);

        inicializarVistas();
        configurarEventos();
    }

    private void inicializarVistas() {
        etUsuarioLogin = findViewById(R.id.etUsuarioLogin);
        etContrasenaLogin = findViewById(R.id.etContrasenaLogin);

        btnEntrar = findViewById(R.id.btnEntrar);
        btnRegresar = findViewById(R.id.btnRegresar);
    }

    private void configurarEventos() {
        btnEntrar.setOnClickListener(v -> iniciarSesion());
        btnRegresar.setOnClickListener(v -> regresarPantallaInicial());
    }

    private void iniciarSesion() {
        if (loginEnProceso) return;

        String usuario = obtenerTexto(etUsuarioLogin);
        String pass = obtenerTexto(etContrasenaLogin);

        limpiarErrores();

        if (TextUtils.isEmpty(usuario)) {
            etUsuarioLogin.setError("Ingresa tu usuario");
            etUsuarioLogin.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(pass)) {
            etContrasenaLogin.setError("Ingresa tu contraseña");
            etContrasenaLogin.requestFocus();
            return;
        }

        loginEnProceso = true;
        actualizarBotonEntrar(false, "Entrando...");

        LoginRequest request = new LoginRequest(usuario, pass);

        authApi.login(request).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                loginEnProceso = false;
                actualizarBotonEntrar(true, "Entrar");

                if (!response.isSuccessful() || response.body() == null) {
                    etUsuarioLogin.setError("Revisa tu usuario");
                    etContrasenaLogin.setError("Revisa tu contraseña");
                    Toast.makeText(InicioSesion.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                    return;
                }

                LoginResponse loginResponse = response.body();

                if (loginResponse.getUsuario() == null || TextUtils.isEmpty(loginResponse.getToken())) {
                    Toast.makeText(InicioSesion.this, "Respuesta inválida del servidor", Toast.LENGTH_SHORT).show();
                    return;
                }

                sesionManager.guardarSesion(
                        loginResponse.getToken(),
                        loginResponse.getUsuario().getId(),
                        loginResponse.getUsuario().getNombre(),
                        loginResponse.getUsuario().getUsername(),
                        loginResponse.getUsuario().getCorreo()
                );

                if (!sesionManager.haySesion()) {
                    Toast.makeText(InicioSesion.this, "No se pudo guardar la sesión", Toast.LENGTH_SHORT).show();
                    return;
                }

                String nombre = loginResponse.getUsuario().getNombre();
                if (TextUtils.isEmpty(nombre)) {
                    nombre = loginResponse.getUsuario().getUsername();
                }

                abrirInicio(nombre);
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                loginEnProceso = false;
                actualizarBotonEntrar(true, "Entrar");

                Toast.makeText(
                        InicioSesion.this,
                        "No se pudo conectar con el servidor: " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    private void actualizarBotonEntrar(boolean enabled, String text) {
        if (btnEntrar != null) {
            btnEntrar.setEnabled(enabled);
            btnEntrar.setText(text);
        }
    }

    private void abrirInicio(String nombreUsuario) {
        if (TextUtils.isEmpty(nombreUsuario)) {
            nombreUsuario = "usuario";
        }

        Toast.makeText(this, "Bienvenido " + nombreUsuario, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, Inicio.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void regresarPantallaInicial() {
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }

    private String obtenerTexto(EditText editText) {
        if (editText == null || editText.getText() == null) {
            return "";
        }

        return editText.getText().toString().trim();
    }

    private void limpiarErrores() {
        if (etUsuarioLogin != null) {
            etUsuarioLogin.setError(null);
        }

        if (etContrasenaLogin != null) {
            etContrasenaLogin.setError(null);
        }
    }
}