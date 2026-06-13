package com.example.sena;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class ContactoActivity extends AppCompatActivity {

    private TextInputEditText etNombreContacto;
    private TextInputEditText etCorreoContacto;
    private TextInputEditText etMensajeContacto;

    private Button btnEnviarMensaje;
    private Button btnRegresarContacto;

    private android.view.View btnCorreoContacto;
    private android.view.View btnWhatsAppContacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacto);

        inicializarVistas();
        precargarDatosUsuario();
        configurarEventos();
    }

    private void inicializarVistas() {
        etNombreContacto = findViewById(R.id.etNombreContacto);
        etCorreoContacto = findViewById(R.id.etCorreoContacto);
        etMensajeContacto = findViewById(R.id.etMensajeContacto);

        btnEnviarMensaje = findViewById(R.id.btnEnviarMensaje);
        btnRegresarContacto = findViewById(R.id.btnRegresarContacto);

        btnCorreoContacto = findViewById(R.id.btnCorreoContacto);
        btnWhatsAppContacto = findViewById(R.id.btnWhatsAppContacto);
    }

    private void precargarDatosUsuario() {
        String user = AdminSesiones.getLoggedUser(this);

        if (!TextUtils.isEmpty(user)) {
            String nombre = Administracion.getNombre(this, user);
            String correo = Administracion.getEmail(this, user);

            if (!TextUtils.isEmpty(nombre) && etNombreContacto != null) {
                etNombreContacto.setText(nombre);
            }

            if (!TextUtils.isEmpty(correo) && etCorreoContacto != null) {
                etCorreoContacto.setText(correo);
            }
        }
    }

    private void configurarEventos() {
        if (btnEnviarMensaje != null) {
            btnEnviarMensaje.setOnClickListener(v -> enviarMensaje());
        }

        if (btnRegresarContacto != null) {
            btnRegresarContacto.setOnClickListener(v -> finish());
        }

        if (btnCorreoContacto != null) {
            btnCorreoContacto.setOnClickListener(v -> abrirCorreoDirecto());
        }

        if (btnWhatsAppContacto != null) {
            btnWhatsAppContacto.setOnClickListener(v -> abrirWhatsApp());
        }
    }

    private void enviarMensaje() {
        limpiarErrores();

        String nombre = obtenerTexto(etNombreContacto);
        String correo = obtenerTexto(etCorreoContacto);
        String mensaje = obtenerTexto(etMensajeContacto);

        if (TextUtils.isEmpty(nombre)) {
            etNombreContacto.setError("Ingresa tu nombre");
            etNombreContacto.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(correo)) {
            etCorreoContacto.setError("Ingresa tu correo");
            etCorreoContacto.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreoContacto.setError("Correo inválido");
            etCorreoContacto.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(mensaje)) {
            etMensajeContacto.setError("Escribe tu mensaje");
            etMensajeContacto.requestFocus();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Mensaje preparado")
                .setMessage("Tu mensaje está listo para enviarse.\n\nPuedes enviarlo por correo desde tu aplicación de email.")
                .setPositiveButton("Enviar por correo", (dialog, which) -> abrirCorreo(nombre, correo, mensaje))
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void abrirCorreoDirecto() {
        String user = AdminSesiones.getLoggedUser(this);
        String nombre = TextUtils.isEmpty(user) ? "" : Administracion.getNombre(this, user);
        String correo = TextUtils.isEmpty(user) ? "" : Administracion.getEmail(this, user);

        abrirCorreo(
                TextUtils.isEmpty(nombre) ? "Usuario SENA" : nombre,
                correo,
                "Hola, necesito ayuda con la aplicación SENA."
        );
    }

    private void abrirCorreo(String nombre, String correoUsuario, String mensaje) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:sena.soporte@example.com"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Soporte SENA");
        intent.putExtra(
                Intent.EXTRA_TEXT,
                "Nombre: " + nombre +
                        "\nCorreo: " + correoUsuario +
                        "\n\nMensaje:\n" + mensaje
        );

        try {
            startActivity(Intent.createChooser(intent, "Enviar correo"));
        } catch (Exception e) {
            Toast.makeText(this, "No se encontró una app de correo", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirWhatsApp() {
        /*
         * Cambia este número cuando tengas uno real.
         * Formato recomendado: país + número, sin + ni espacios.
         */
        String numero = "5210000000000";
        String mensaje = "Hola, necesito ayuda con la aplicación SENA.";

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("https://wa.me/" + numero + "?text=" + Uri.encode(mensaje)));

        try {
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir WhatsApp", Toast.LENGTH_SHORT).show();
        }
    }

    private String obtenerTexto(TextInputEditText editText) {
        if (editText == null || editText.getText() == null) return "";
        return editText.getText().toString().trim();
    }

    private void limpiarErrores() {
        if (etNombreContacto != null) etNombreContacto.setError(null);
        if (etCorreoContacto != null) etCorreoContacto.setError(null);
        if (etMensajeContacto != null) etMensajeContacto.setError(null);
    }
}