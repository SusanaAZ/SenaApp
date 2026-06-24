package com.example.sena;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Perfil extends BaseActivity {

    private TextView tvNombre;
    private TextView tvNivel;
    private ImageView imgAvatar;
    private ImageView btnSettings;

    private View layoutProgreso;
    private View btnRegresar;

    private TextView btnX;
    private TextView btnInstagram;
    private TextView btnFacebook;

    private LinearLayout navDiccionario;
    private LinearLayout navProgreso;
    private LinearLayout navPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);
        setupGlobalChatButton();

        inicializarVistas();
        pintarPerfil();
        configurarEventos();
    }

    @Override
    protected void onResume() {
        super.onResume();
        pintarPerfil();
    }

    private void inicializarVistas() {
        tvNombre = findViewByIdSeguro(R.id.tvNombre);
        tvNivel = findViewByIdSeguro(R.id.tvNivel);
        imgAvatar = findViewByIdSeguro(R.id.imgAvatar);
        btnSettings = findViewByIdSeguro(R.id.btnSettings);

        layoutProgreso = findViewByIdSeguro(R.id.layoutProgreso);
        btnRegresar = findViewByIdSeguro(R.id.btnRegresar);

        btnX = findViewByIdSeguro(R.id.btnX);
        btnInstagram = findViewByIdSeguro(R.id.btnInstagram);
        btnFacebook = findViewByIdSeguro(R.id.btnFacebook);

        navDiccionario = findViewByIdSeguro(R.id.navDiccionario);
        navProgreso = findViewByIdSeguro(R.id.navProgreso);
        navPerfil = findViewByIdSeguro(R.id.navPerfil);
    }

    private void pintarPerfil() {
        String user = AdminSesiones.getLoggedUser(this);

        if (TextUtils.isEmpty(user)) {
            if (tvNombre != null) {
                tvNombre.setText("Invitado");
            }

            if (tvNivel != null) {
                tvNivel.setText("Sin sesión");
            }

            if (imgAvatar != null) {
                imgAvatar.setImageResource(R.drawable.ic_perfil);
            }

            return;
        }

        String nombre = Administracion.getNombre(this, user);
        String correo = Administracion.getEmail(this, user);
        int nivel = Administracion.getNivel(this, user);
        int puntos = Administracion.getPuntos(this, user);
        boolean premium = PremiumManager.esPremium(this);
        int avatar = Administracion.getAvatar(this, user);

        if (TextUtils.isEmpty(nombre)) {
            nombre = user;
        }

        if (tvNombre != null) {
            tvNombre.setText(nombre);
        }

        if (tvNivel != null) {
            String estado = premium ? "Premium" : "Gratis";
            tvNivel.setText("Nivel " + nivel + " · " + puntos + " XP · " + estado);
        }

        if (imgAvatar != null) {
            imgAvatar.setImageResource(obtenerAvatarDrawable(avatar));
        }
    }

    private void configurarEventos() {
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> abrirActividad(Configuracion.class));
        }

        if (layoutProgreso != null) {
            layoutProgreso.setOnClickListener(v -> abrirActividad(Progreso.class));
        }

        if (btnX != null) {
            btnX.setOnClickListener(v -> abrirLink("https://x.com/"));
        }

        if (btnInstagram != null) {
            btnInstagram.setOnClickListener(v -> abrirLink("https://www.instagram.com/"));
        }

        if (btnFacebook != null) {
            btnFacebook.setOnClickListener(v -> abrirLink("https://www.facebook.com/"));
        }

        if (navDiccionario != null) {
            navDiccionario.setOnClickListener(v -> abrirActividad(AbecedarioMenuActivity.class));
        }

        if (navProgreso != null) {
            navProgreso.setOnClickListener(v -> abrirActividad(Progreso.class));
        }

        if (navPerfil != null) {
            navPerfil.setOnClickListener(v ->
                    Toast.makeText(this, "Ya estás en Perfil", Toast.LENGTH_SHORT).show()
            );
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

    private void abrirActividad(Class<?> clase) {
        try {
            Intent intent = new Intent(this, clase);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Pantalla no disponible", Toast.LENGTH_SHORT).show();
        }
    }

    private void abrirLink(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show();
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends View> T findViewByIdSeguro(int id) {
        try {
            return (T) findViewById(id);
        } catch (Exception e) {
            return null;
        }
    }
}