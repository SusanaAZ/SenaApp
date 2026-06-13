package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class InicioSesion extends AppCompatActivity {

    private EditText etUsuarioLogin;
    private EditText etContrasenaLogin;

    private MaterialButton btnEntrar;
    private MaterialButton btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_sesion);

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

        int resultado = Administracion.login(this, usuario, pass);

        switch (resultado) {
            case 0:
                abrirInicio(usuario);
                break;

            case 1:
                etUsuarioLogin.setError("Ese usuario no existe");
                etUsuarioLogin.requestFocus();
                Toast.makeText(this, "Ese usuario no existe. Regístrate primero.", Toast.LENGTH_SHORT).show();
                break;

            case 2:
                etContrasenaLogin.setError("Contraseña incorrecta");
                etContrasenaLogin.requestFocus();
                Toast.makeText(this, "Contraseña incorrecta.", Toast.LENGTH_SHORT).show();
                break;

            case 3:
            default:
                Toast.makeText(this, "Completa usuario y contraseña.", Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private void abrirInicio(String usuario) {
        /*
         * Administracion.login(...) ya guarda la sesión.
         * No hace falta volver a llamar SessionManager.setLoggedUser(...).
         */

        String userLogueado = AdminSesiones.getLoggedUser(this);

        if (TextUtils.isEmpty(userLogueado)) {
            userLogueado = usuario;
        }

        String nombre = Administracion.getNombre(this, userLogueado);

        if (TextUtils.isEmpty(nombre)) {
            nombre = userLogueado;
        }

        Toast.makeText(this, "Bienvenido " + nombre, Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, Inicio.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void regresarPantallaInicial() {
        boolean abierto = abrirPrimeraPantallaDisponible(
                "com.example.sena.MainActivity",
                "com.example.sena.Bienvenida"
        );

        if (!abierto) {
            finish();
        }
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
                // Probamos el siguiente nombre.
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
        if (etUsuarioLogin != null) {
            etUsuarioLogin.setError(null);
        }

        if (etContrasenaLogin != null) {
            etContrasenaLogin.setError(null);
        }
    }
}