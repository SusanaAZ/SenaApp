package com.example.sena;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sena.api.ApiClient;
import com.example.sena.api.ContactoApi;
import com.example.sena.dto.ContactoRequest;
import com.example.sena.dto.MensajeResponse;
import com.google.android.material.textfield.TextInputEditText;

<<<<<<< HEAD
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContactoActivity extends AppCompatActivity {
=======
public class ContactoActivity extends BaseActivity {
>>>>>>> 495f3f61330dc4d3f3428bb3373c8aeebdb4c7e4

    private TextInputEditText etNombreContacto;
    private TextInputEditText etCorreoContacto;
    private TextInputEditText etMensajeContacto;

    private Button btnEnviarMensaje;
    private Button btnRegresarContacto;

    private SesionManager sesionManager;
    private ContactoApi contactoApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacto);

        sesionManager = new SesionManager(this);
        contactoApi = ApiClient.getRetrofit().create(ContactoApi.class);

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
    }

    private void precargarDatosUsuario() {
        if (!sesionManager.haySesion()) return;

        String nombre = sesionManager.getNombre();
        String correo = sesionManager.getCorreo();

        if (TextUtils.isEmpty(nombre)) {
            nombre = sesionManager.getUsername();
        }

        if (!TextUtils.isEmpty(nombre) && etNombreContacto != null) {
            etNombreContacto.setText(nombre);
        }

        if (!TextUtils.isEmpty(correo) && etCorreoContacto != null) {
            etCorreoContacto.setText(correo);
        }
    }

    private void configurarEventos() {
        if (btnEnviarMensaje != null) {
            btnEnviarMensaje.setOnClickListener(v -> enviarMensaje());
        }

        if (btnRegresarContacto != null) {
            btnRegresarContacto.setOnClickListener(v -> finish());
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

        btnEnviarMensaje.setEnabled(false);
        btnEnviarMensaje.setText("Enviando...");

        ContactoRequest request = new ContactoRequest(nombre, correo, mensaje);

        contactoApi.enviarMensaje(request).enqueue(new Callback<MensajeResponse>() {
            @Override
            public void onResponse(Call<MensajeResponse> call, Response<MensajeResponse> response) {
                btnEnviarMensaje.setEnabled(true);
                btnEnviarMensaje.setText("Enviar mensaje");

                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(
                            ContactoActivity.this,
                            response.body().getMensaje(),
                            Toast.LENGTH_LONG
                    ).show();

                    etMensajeContacto.setText("");
                } else {
                    Toast.makeText(
                            ContactoActivity.this,
                            "No se pudo enviar el mensaje",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(Call<MensajeResponse> call, Throwable t) {
                btnEnviarMensaje.setEnabled(true);
                btnEnviarMensaje.setText("Enviar mensaje");

                Toast.makeText(
                        ContactoActivity.this,
                        "No se pudo conectar con el servidor",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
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