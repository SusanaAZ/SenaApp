package com.example.sena;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class RankingActivity extends BaseActivity {

    private TextView tvTituloRanking;
    private TextView tvSubtituloRanking;
    private TextView tvMiPosicionRanking;
    private TextView tvMiDetalleRanking;

    private ListView lvRanking;
    private Button btnRegresarRanking;

    private List<RankingManager.RankingItem> ranking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ranking);
        setupGlobalChatButton();

        inicializarVistas();
        configurarEventos();
        cargarRanking();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarRanking();
    }

    private void inicializarVistas() {
        tvTituloRanking = findViewById(R.id.tvTituloRanking);
        tvSubtituloRanking = findViewById(R.id.tvSubtituloRanking);
        tvMiPosicionRanking = findViewById(R.id.tvMiPosicionRanking);
        tvMiDetalleRanking = findViewById(R.id.tvMiDetalleRanking);

        lvRanking = findViewById(R.id.lvRanking);
        btnRegresarRanking = findViewById(R.id.btnRegresarRanking);
    }

    private void configurarEventos() {
        if (btnRegresarRanking != null) {
            btnRegresarRanking.setOnClickListener(v -> finish());
        }
    }

    private void cargarRanking() {
        ranking = RankingManager.obtenerRankingLocal(this);

        if (tvTituloRanking != null) {
            tvTituloRanking.setText("Ranking");
        }

        if (tvSubtituloRanking != null) {
            tvSubtituloRanking.setText("Compara tu avance con otros estudiantes");
        }

        int posicion = RankingManager.obtenerPosicionUsuario(this);

        if (posicion > 0) {
            if (tvMiPosicionRanking != null) {
                tvMiPosicionRanking.setText("Tu posición: #" + posicion);
            }

            String user = AdminSesiones.getLoggedUser(this);
            int puntos = Administracion.getPuntos(this, user);
            int nivel = Administracion.getNivel(this, user);

            if (tvMiDetalleRanking != null) {
                tvMiDetalleRanking.setText("Nivel " + nivel + " · " + puntos + " XP");
            }
        } else {
            if (tvMiPosicionRanking != null) {
                tvMiPosicionRanking.setText("Tu posición aparecerá aquí");
            }

            if (tvMiDetalleRanking != null) {
                tvMiDetalleRanking.setText("Completa actividades para entrar al ranking.");
            }
        }

        if (lvRanking != null) {
            lvRanking.setAdapter(new RankingAdapter());
        }
    }

    private class RankingAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return ranking == null ? 0 : ranking.size();
        }

        @Override
        public Object getItem(int position) {
            return ranking.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = convertView;

            if (view == null) {
                view = LayoutInflater.from(RankingActivity.this)
                        .inflate(R.layout.item_ranking_usuario, parent, false);
            }

            TextView tvPosicion = view.findViewById(R.id.tvPosicionRanking);
            ImageView imgAvatar = view.findViewById(R.id.imgAvatarRanking);
            TextView tvNombre = view.findViewById(R.id.tvNombreRanking);
            TextView tvDetalle = view.findViewById(R.id.tvDetalleRanking);
            TextView tvPuntos = view.findViewById(R.id.tvPuntosRanking);

            RankingManager.RankingItem item = ranking.get(position);

            if (tvPosicion != null) {
                tvPosicion.setText("#" + item.getPosicion());
            }

            if (imgAvatar != null) {
                imgAvatar.setImageResource(obtenerAvatarDrawable(item.getAvatar()));
            }

            if (tvNombre != null) {
                tvNombre.setText(item.getNombre());
            }

            if (tvDetalle != null) {
                tvDetalle.setText("Nivel " + item.getNivel() + " · Racha " + item.getRacha() + " días");
            }

            if (tvPuntos != null) {
                tvPuntos.setText(item.getPuntos() + " XP");
            }

            return view;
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
}