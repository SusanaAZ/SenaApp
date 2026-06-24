package com.example.sena;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class EditarPerfilActivity extends BaseActivity {

    private ImageView imgAvatarEditar;

    private TextInputEditText etNombreEditar;
    private TextInputEditText etUsuarioEditar;
    private TextInputEditText etCorreoEditar;

    private Button btnCambiarAvatar;
    private Button btnGuardarPerfil;
    private Button btnRegresarEditarPerfil;

    private int avatarSeleccionado = 0;
    private String usuarioActual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_perfil);
        setupGlobalChatButton();

        inicializarVistas();
        cargarDatosActuales();
        configurarEventos();
    }

    private void inicializarVistas() {
        imgAvatarEditar = findViewById(R.id.imgAvatarEditar);

        etNombreEditar = findViewById(R.id.etNombreEditar);
        etUsuarioEditar = findViewById(R.id.etUsuarioEditar);
        etCorreoEditar = findViewById(R.id.etCorreoEditar);

        btnCambiarAvatar = findViewById(R.id.btnCambiarAvatar);
        btnGuardarPerfil = findViewById(R.id.btnGuardarPerfil);
        btnRegresarEditarPerfil = findViewById(R.id.btnRegresarEditarPerfil);
    }

    private void cargarDatosActuales() {
        usuarioActual = AdminSesiones.getLoggedUser(this);

        if (TextUtils.isEmpty(usuarioActual)) {
            Toast.makeText(this, "Inicia sesión para editar tu perfil", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        String nombre = Administracion.getNombre(this, usuarioActual);
        String correo = Administracion.getEmail(this, usuarioActual);
        avatarSeleccionado = Administracion.getAvatar(this, usuarioActual);

        if (TextUtils.isEmpty(nombre)) nombre = usuarioActual;

        if (etNombreEditar != null) etNombreEditar.setText(nombre);
        if (etUsuarioEditar != null) etUsuarioEditar.setText(usuarioActual);
        if (etCorreoEditar != null) etCorreoEditar.setText(correo);

        /*
         * Por ahora no permitimos cambiar username porque mover llaves
         * locales en SharedPreferences puede romper progreso.
         * Con Spring Boot sí lo hacemos bien.
         */
        if (etUsuarioEditar != null) {
            etUsuarioEditar.setEnabled(false);
        }

        pintarAvatar();
    }

    private void configurarEventos() {
        if (btnCambiarAvatar != null) {
            btnCambiarAvatar.setOnClickListener(v -> mostrarDialogoAvatar());
        }

        if (btnGuardarPerfil != null) {
            btnGuardarPerfil.setOnClickListener(v -> guardarPerfil());
        }

        if (btnRegresarEditarPerfil != null) {
            btnRegresarEditarPerfil.setOnClickListener(v -> finish());
        }
    }

    private void mostrarDialogoAvatar() {
        android.view.View view = getLayoutInflater().inflate(R.layout.dialog_avatar, null);

        ImageView img1 = view.findViewById(R.id.imgAvatar1);
        ImageView img2 = view.findViewById(R.id.imgAvatar2);
        ImageView img3 = view.findViewById(R.id.imgAvatar3);
        ImageView img4 = view.findViewById(R.id.imgAvatar4);
        ImageView img5 = view.findViewById(R.id.imgAvatar5);
        ImageView img6 = view.findViewById(R.id.imgAvatar6);
        Button btnCancelar = view.findViewById(R.id.btnCancelarAvatar);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(view)
                .create();

        if (img1 != null) img1.setOnClickListener(v -> seleccionarAvatar(dialog, 1));
        if (img2 != null) img2.setOnClickListener(v -> seleccionarAvatar(dialog, 2));
        if (img3 != null) img3.setOnClickListener(v -> seleccionarAvatar(dialog, 3));
        if (img4 != null) img4.setOnClickListener(v -> seleccionarAvatar(dialog, 4));
        if (img5 != null) img5.setOnClickListener(v -> seleccionarAvatar(dialog, 5));
        if (img6 != null) img6.setOnClickListener(v -> seleccionarAvatar(dialog, 6));

        if (btnCancelar != null) {
            btnCancelar.setOnClickListener(v -> dialog.dismiss());
        }

        dialog.show();
    }

    private void seleccionarAvatar(AlertDialog dialog, int avatar) {
        avatarSeleccionado = avatar;
        pintarAvatar();

        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private void pintarAvatar() {
        if (imgAvatarEditar != null) {
            imgAvatarEditar.setImageResource(obtenerAvatarDrawable(avatarSeleccionado));
        }
    }

    private int obtenerAvatarDrawable(int avatar) {
        switch (avatar) {
            case 1:
                return R.drawable.ic_perfil;
            case 2:
                return R.drawable.perfil;
            case 3:
                return R.drawable.ic_perfil;
            case 4:
                return R.drawable.perfil;
            case 5:
                return R.drawable.ic_perfil;
            case 6:
                return R.drawable.perfil;
            default:
                return R.drawable.ic_perfil;
        }
    }

    private void guardarPerfil() {
        limpiarErrores();

        String nombre = obtenerTexto(etNombreEditar);
        String correo = obtenerTexto(etCorreoEditar);

        if (TextUtils.isEmpty(nombre)) {
            etNombreEditar.setError("Ingresa tu nombre");
            etNombreEditar.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(correo)) {
            etCorreoEditar.setError("Ingresa tu correo");
            etCorreoEditar.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreoEditar.setError("Correo inválido");
            etCorreoEditar.requestFocus();
            return;
        }

        int resultado = Administracion.actualizarPerfil(
                this,
                usuarioActual,
                nombre,
                correo,
                avatarSeleccionado
        );

        if (resultado == 0) {
            Toast.makeText(this, "Perfil actualizado", Toast.LENGTH_SHORT).show();
            finish();
        } else if (resultado == 2) {
            etCorreoEditar.setError("Correo inválido");
            etCorreoEditar.requestFocus();
        } else {
            Toast.makeText(this, "No se pudo actualizar el perfil", Toast.LENGTH_SHORT).show();
        }
    }

    private String obtenerTexto(TextInputEditText editText) {
        if (editText == null || editText.getText() == null) return "";
        return editText.getText().toString().trim();
    }

    private void limpiarErrores() {
        if (etNombreEditar != null) etNombreEditar.setError(null);
        if (etCorreoEditar != null) etCorreoEditar.setError(null);
    }
}