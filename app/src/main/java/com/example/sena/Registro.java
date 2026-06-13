package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class Registro extends AppCompatActivity {

    private EditText etCorreo;
    private EditText etUsuario;
    private EditText etContrasenaReg;

    private MaterialButton btnCrearCuenta;
    private MaterialButton btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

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

        int resultado = Administracion.register(this, correo, usuario, pass);

        switch (resultado) {
            case 0:
                Toast.makeText(this, "Cuenta creada. Bienvenido " + usuario, Toast.LENGTH_SHORT).show();
                irAInicio();
                break;

            case 1:
                Toast.makeText(this, "Completa todos los campos.", Toast.LENGTH_SHORT).show();
                break;

            case 2:
                etUsuario.setError("Ese usuario ya existe");
                etUsuario.requestFocus();
                Toast.makeText(this, "Ese usuario ya existe.", Toast.LENGTH_SHORT).show();
                break;

            case 3:
                etCorreo.setError("Correo inválido");
                etCorreo.requestFocus();
                Toast.makeText(this, "Correo inválido.", Toast.LENGTH_SHORT).show();
                break;

            case 4:
                etContrasenaReg.setError("Usa mínimo 6 caracteres");
                etContrasenaReg.requestFocus();
                Toast.makeText(this, "La contraseña debe tener mínimo 6 caracteres.", Toast.LENGTH_SHORT).show();
                break;

            default:
                Toast.makeText(this, "No se pudo crear la cuenta.", Toast.LENGTH_SHORT).show();
                break;
        }
    }

    private void irAInicio() {
        /*
         * Administracion.register(...) ya deja al usuario logueado.
         * Por eso entramos directo a Inicio limpiando la pila.
         */
        Intent intent = new Intent(this, Inicio.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void regresarInicio() {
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