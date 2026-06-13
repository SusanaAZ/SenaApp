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

import com.google.android.material.textfield.TextInputEditText;

public class Configuracion extends AppCompatActivity {

    private ImageView btnBack;
    private ImageView btnSettings;

    private View btnRegresar;
    private View btnTerminos;
    private View btnCerrarSesion;
    private View btnEliminarCuenta;
    private View btnContacto;

    private TextView tvNombreUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracion);

        inicializarVistas();
        pintarUsuario();
        configurarEventos();
    }

    private void inicializarVistas() {
        btnBack = findViewById(R.id.btnBack);
        btnSettings = findViewById(R.id.btnSettings);

        // Algunos layouts anteriores tenían botón regresar normal.
        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);

        tvNombreUsuario = findViewByIdSeguro(R.id.tvNombreUsuario);

        btnTerminos = findViewByIdSeguro(R.id.btnTerminos);
        btnCerrarSesion = findViewByIdSeguro(R.id.btnCerrarSesion);
        btnEliminarCuenta = findViewByIdSeguro(R.id.btnEliminarCuenta);

        // Agrega android:id="@+id/btnContacto" al bloque de Contáctanos.
        btnContacto = findViewByIdSeguro(getIdPorNombre("btnContacto"));
    }

    private void pintarUsuario() {
        String user = AdminSesiones.getLoggedUser(this);

        if (TextUtils.isEmpty(user)) {
            if (tvNombreUsuario != null) {
                tvNombreUsuario.setText("Invitado");
            }
            return;
        }

        String nombre = Administracion.getNombre(this, user);

        if (TextUtils.isEmpty(nombre)) {
            nombre = user;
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
            btnTerminos.setOnClickListener(v -> abrirPrimeraPantallaDisponible(
                    "com.example.sena.TerminosActivity",
                    "com.example.sena.Terminos",
                    "com.example.sena.TerminosCondiciones"
            ));
        }

        if (btnContacto != null) {
            btnContacto.setOnClickListener(v -> abrirPrimeraPantallaDisponible(
                    "com.example.sena.ContactoActivity",
                    "com.example.sena.Contacto"
            ));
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
                .setPositiveButton("Sí, cerrar", (dialog, which) -> {
                    AdminSesiones.logout(this);
                    Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show();
                    irABienvenida();
                })
                .setNegativeButton("Cancelar", null)
                .show();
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

                String user = AdminSesiones.getLoggedUser(this);

                if (TextUtils.isEmpty(user)) {
                    Toast.makeText(this, "No hay una cuenta activa", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();
                    irABienvenida();
                    return;
                }

                Administracion.eliminarCuenta(this, user);
                Toast.makeText(this, "Cuenta eliminada", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
                irABienvenida();
            });
        }

        dialog.show();
    }

    private void irABienvenida() {
        abrirPrimeraPantallaDisponibleLimpiandoPila(
                "com.example.sena.Bienvenida",
                "com.example.sena.MainActivity"
        );
    }

    private void abrirPrimeraPantallaDisponible(String... nombresClases) {
        for (String nombreClase : nombresClases) {
            try {
                Class<?> clase = Class.forName(nombreClase);
                Intent intent = new Intent(this, clase);
                startActivity(intent);
                return;
            } catch (ClassNotFoundException ignored) {
                // Probamos con el siguiente nombre.
            }
        }

        Toast.makeText(this, "Pantalla no encontrada", Toast.LENGTH_SHORT).show();
    }

    private void abrirPrimeraPantallaDisponibleLimpiandoPila(String... nombresClases) {
        for (String nombreClase : nombresClases) {
            try {
                Class<?> clase = Class.forName(nombreClase);
                Intent intent = new Intent(this, clase);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                return;
            } catch (ClassNotFoundException ignored) {
                // Probamos con el siguiente nombre.
            }
        }

        finish();
    }

    private int getIdPorNombre(String nombreId) {
        return getResources().getIdentifier(nombreId, "id", getPackageName());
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