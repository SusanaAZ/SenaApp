package com.example.sena;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sena.api.ApiClient;
import com.example.sena.api.AuthApi;
import com.google.android.material.textfield.TextInputEditText;

<<<<<<< HEAD
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Configuracion extends AppCompatActivity {
=======
public class Configuracion extends BaseActivity {
>>>>>>> 495f3f61330dc4d3f3428bb3373c8aeebdb4c7e4

    private ImageView btnBack;
    private ImageView btnSettings;

    private View btnRegresar;
    private View btnTerminos;
    private View btnCerrarSesion;
    private View btnEliminarCuenta;
    private View btnContacto;

    private TextView tvNombreUsuario;

    private SesionManager sesionManager;
    private AuthApi authApi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracion);

        sesionManager = new SesionManager(this);
        authApi = ApiClient.getRetrofit().create(AuthApi.class);

        inicializarVistas();
        pintarUsuario();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnBack = findViewByIdSeguro(R.id.btnBack);
        btnSettings = findViewByIdSeguro(R.id.btnSettings);

        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);
        tvNombreUsuario = findViewByIdSeguro(R.id.tvNombreUsuario);

        btnTerminos = findViewByIdSeguro(R.id.btnTerminos);
        btnContacto = findViewByIdSeguro(R.id.btnContacto);
        btnCerrarSesion = findViewByIdSeguro(R.id.btnCerrarSesion);
        btnEliminarCuenta = findViewByIdSeguro(R.id.btnEliminarCuenta);
    }

    private void pintarUsuario() {
        if (!sesionManager.haySesion()) {
            if (tvNombreUsuario != null) {
                tvNombreUsuario.setText("Invitado");
            }
            return;
        }

        String nombre = sesionManager.getNombre();

        if (TextUtils.isEmpty(nombre)) {
            nombre = sesionManager.getUsername();
        }

        if (TextUtils.isEmpty(nombre)) {
            nombre = "Usuario SENA";
        }

        if (tvNombreUsuario != null) {
            tvNombreUsuario.setText(nombre);
        }
    }

    private void configurarEventos() {
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (btnSettings != null) {
            btnSettings.setOnClickListener(v ->
                    Toast.makeText(this, "Ya estás en Configuración", Toast.LENGTH_SHORT).show()
            );
        }

        if (btnTerminos != null) {
            btnTerminos.setOnClickListener(v -> abrirActividad(TerminosActivity.class));
        }

        if (btnContacto != null) {
            btnContacto.setOnClickListener(v -> abrirActividad(ContactoActivity.class));
        }

        if (btnCerrarSesion != null) {
            btnCerrarSesion.setOnClickListener(v -> confirmarCerrarSesion());
        }

        if (btnEliminarCuenta != null) {
            btnEliminarCuenta.setOnClickListener(v -> mostrarDialogoEliminarCuenta());
        }
    }

    private void confirmarCerrarSesion() {
        new AlertDialog.Builder(this)
                .setTitle("Cerrar sesión")
                .setMessage("¿Seguro que quieres cerrar sesión?")
                .setPositiveButton("Sí, cerrar", (dialog, which) -> cerrarSesion())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void cerrarSesion() {
        String bearerToken = sesionManager.getBearerToken();

        if (bearerToken == null) {
            sesionManager.cerrarSesion();
            irAPantallaInicial();
            return;
        }

        authApi.logout(bearerToken).enqueue(new Callback<com.example.sena.dto.MensajeResponse>() {
            @Override
            public void onResponse(Call<com.example.sena.dto.MensajeResponse> call, Response<com.example.sena.dto.MensajeResponse> response) {
                sesionManager.cerrarSesion();
                Toast.makeText(Configuracion.this, "Sesión cerrada", Toast.LENGTH_SHORT).show();
                irAPantallaInicial();
            }

            @Override
            public void onFailure(Call<com.example.sena.dto.MensajeResponse> call, Throwable t) {
                sesionManager.cerrarSesion();
                Toast.makeText(Configuracion.this, "Sesión cerrada localmente", Toast.LENGTH_SHORT).show();
                irAPantallaInicial();
            }
        });
    }

    private void mostrarDialogoEliminarCuenta() {
        View view = getLayoutInflater().inflate(R.layout.dialog_eliminar_cuenta, null);

        TextInputEditText etConfirmar = view.findViewById(R.id.etConfirmarEliminarCuenta);
        Button btnConfirmar = view.findViewById(R.id.btnConfirmarEliminarCuenta);
        Button btnCancelar = view.findViewById(R.id.btnCancelarEliminarCuenta);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .create();

        if (btnCancelar != null) {
            btnCancelar.setOnClickListener(v -> dialog.dismiss());
        }

        if (btnConfirmar != null) {
            btnConfirmar.setOnClickListener(v -> {
                String texto = "";

                if (etConfirmar != null && etConfirmar.getText() != null) {
                    texto = etConfirmar.getText().toString().trim();
                }

                if (!"ELIMINAR".equalsIgnoreCase(texto)) {
                    if (etConfirmar != null) {
                        etConfirmar.setError("Escribe ELIMINAR para confirmar");
                        etConfirmar.requestFocus();
                    }
                    return;
                }

                dialog.dismiss();
                Toast.makeText(this, "La eliminación de cuenta se conectará al backend después", Toast.LENGTH_LONG).show();
            });
        }

        dialog.show();
    }

    private void irAPantallaInicial() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void abrirActividad(Class<?> clase) {
        try {
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends View> T findViewByIdSeguro(int id) {
        if (id == 0) return null;
        try {
            return (T) findViewById(id);
        } catch (Exception e) {
            return null;
        }
    }
}