package com.example.sena;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class HistorialActivity extends BaseActivity {

    private TextView tvTituloHistorial;
    private ListView lvHistorial;
    private Button btnRegresarHistorial;

    private List<HistorialManager.HistorialItem> historial;
    private HistorialAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);
        setupGlobalChatButton();

        inicializarVistas();
        configurarEventos();
        cargarHistorial();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarHistorial();
    }

    private void inicializarVistas() {
        tvTituloHistorial = findViewById(R.id.tvTituloHistorial);
        lvHistorial = findViewById(R.id.lvHistorial);
        btnRegresarHistorial = findViewById(R.id.btnRegresarHistorial);
    }

    private void configurarEventos() {
        if (btnRegresarHistorial != null) {
            btnRegresarHistorial.setOnClickListener(v -> finish());
        }
    }

    private void cargarHistorial() {
        historial = HistorialManager.obtenerHistorial(this);

        if (tvTituloHistorial != null) {
            tvTituloHistorial.setText("Historial");
        }

        if (lvHistorial != null) {
            if (adapter == null) {
                adapter = new HistorialAdapter();
                lvHistorial.setAdapter(adapter);
                lvHistorial.setOnItemClickListener((parent, view, position, id) -> mostrarDetalle(position));
            } else {
                adapter.notifyDataSetChanged();
            }
        }
    }

    private void mostrarDetalle(int position) {
        if (historial == null || position < 0 || position >= historial.size()) return;

        HistorialManager.HistorialItem item = historial.get(position);

        Toast.makeText(
                this,
                item.getTitulo() + "\n" + item.getDescripcion(),
                Toast.LENGTH_LONG
        ).show();
    }

    private class HistorialAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return historial == null ? 0 : historial.size();
        }

        @Override
        public Object getItem(int position) {
            return historial.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = convertView;

            if (view == null) {
                view = LayoutInflater.from(HistorialActivity.this)
                        .inflate(R.layout.item_historial_actividad, parent, false);
            }

            TextView tvIcono = view.findViewById(R.id.tvIconoActividad);
            TextView tvTitulo = view.findViewById(R.id.tvTituloActividad);
            TextView tvDescripcion = view.findViewById(R.id.tvDescripcionActividad);
            TextView tvPuntos = view.findViewById(R.id.tvPuntosActividad);
            TextView tvFecha = view.findViewById(R.id.tvFechaActividad);

            HistorialManager.HistorialItem item = historial.get(position);

            if (tvIcono != null) {
                tvIcono.setText(iconoPorTipo(item.getTipo()));
            }

            if (tvTitulo != null) {
                tvTitulo.setText(item.getTitulo());
            }

            if (tvDescripcion != null) {
                tvDescripcion.setText(item.getDescripcion());
            }

            if (tvPuntos != null) {
                tvPuntos.setText("+" + item.getPuntos());
            }

            if (tvFecha != null) {
                tvFecha.setText(item.getFecha());
            }

            return view;
        }

        private String iconoPorTipo(String tipo) {
            if (tipo == null) return "✓";

            tipo = tipo.toLowerCase();

            if (tipo.contains("quiz") || tipo.contains("cuestionario")) return "?";
            if (tipo.contains("juego")) return "★";
            if (tipo.contains("premium")) return "P";
            if (tipo.contains("perfil")) return "Perfil";

            return "✓";
        }
    }
}