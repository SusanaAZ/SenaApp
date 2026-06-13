package com.example.sena;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class CambiarContrasenaActivity extends AppCompatActivity {

    private TextInputEditText etContrasenaActual;
    private TextInputEditText etNuevaContrasena;
    private TextInputEditText etConfirmarContrasena;

    private Button btnGuardarContrasena;
    private Button btnRegresarContrasena;

    private String usuarioActual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cambiar_contrasena);

        inicializarVistas();
        validarSesion();
        configurarEventos();
    }

    private void inicializarVistas() {
        etContrasenaActual = findViewById(R.id.etContrasenaActual);
        etNuevaContrasena = findViewById(R.id.etNuevaContrasena);
        etConfirmarContrasena = findViewById(R.id.etConfirmarContrasena);

        btnGuardarContrasena = findViewById(R.id.btnGuardarContrasena);
        btnRegresarContrasena = findViewById(R.id.btnRegresarContrasena);
    }

    private void validarSesion() {
        usuarioActual = AdminSesiones.getLoggedUser(this);

        if (TextUtils.isEmpty(usuarioActual)) {
            Toast.makeText(this, "Inicia sesión para cambiar tu contraseña", Toast.LENGTH_SHORT).show();
            finish();
        }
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

        if (TextUtils.isEmpty(confirmar)) {
            etConfirmarContrasena.setError("Confirma la nueva contraseña");
            etConfirmarContrasena.requestFocus();
            return;
        }

        int resultado = Administracion.cambiarPassword(
                this,
                usuarioActual,
                actual,
                nueva,
                confirmar
        );

        switch (resultado) {
            case 0:
                Toast.makeText(this, "Contraseña actualizada", Toast.LENGTH_SHORT).show();
                finish();
                break;

            case 1:
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
                break;

            case 2:
                etContrasenaActual.setError("Contraseña actual incorrecta");
                etContrasenaActual.requestFocus();
                break;

            case 3:
                etNuevaContrasena.setError("Usa mínimo 6 caracteres");
                etNuevaContrasena.requestFocus();
                break;

            case 4:
                etConfirmarContrasena.setError("Las contraseñas no coinciden");
                etConfirmarContrasena.requestFocus();
                break;

            default:
                Toast.makeText(this, "No se pudo cambiar la contraseña", Toast.LENGTH_SHORT).show();
                break;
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