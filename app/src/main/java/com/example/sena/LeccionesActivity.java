package com.example.sena;

import android.content.Intent;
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

public class LeccionesActivity extends BaseActivity {

    private TextView tvTituloLeccionesPantalla;
    private TextView tvSubtituloLecciones;
    private ListView lvLecciones;
    private Button btnRegresarLecciones;

    private String moduleKey;
    private String title;

    private List<String> sectionTitles;
    private List<String> sectionIds;

    private SesionManager sesionManager;
    private LeccionesAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lecciones);
        setupGlobalChatButton();

        sesionManager = new SesionManager(this);

        recibirExtras();
        inicializarVistas();
        configurarEventos();
        cargarLecciones();
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarResumenProgreso();

        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private void recibirExtras() {
        moduleKey = getIntent().getStringExtra("MODULE_KEY");
        title = getIntent().getStringExtra("TITLE");

        if (moduleKey == null || moduleKey.trim().isEmpty()) {
            moduleKey = ModuleStructure.INTRO;
        }

        if (title == null || title.trim().isEmpty()) {
            title = "Lecciones";
        }
    }

    private void inicializarVistas() {
        tvTituloLeccionesPantalla = findViewById(R.id.tvTituloLeccionesPantalla);
        tvSubtituloLecciones = findViewById(R.id.tvSubtituloLecciones);
        lvLecciones = findViewById(R.id.lvLecciones);
        btnRegresarLecciones = findViewById(R.id.btnRegresarLecciones);
    }

    private void configurarEventos() {
        if (btnRegresarLecciones != null) {
            btnRegresarLecciones.setOnClickListener(v -> finish());
        }
    }

    private void cargarLecciones() {
        sectionTitles = ModuleStructure.getSectionTitles(moduleKey);
        sectionIds = ModuleStructure.getSectionIds(moduleKey);

        if (tvTituloLeccionesPantalla != null) {
            tvTituloLeccionesPantalla.setText(title);
        }

        actualizarResumenProgreso();

        if (lvLecciones != null) {
            adapter = new LeccionesAdapter();
            lvLecciones.setAdapter(adapter);

            lvLecciones.setOnItemClickListener((parent, view, position, id) -> abrirLeccion(position));
        }
    }

    private void actualizarResumenProgreso() {
        if (tvSubtituloLecciones != null) {
            int percent = ModuleProgressManager.getProgressPercent(this, moduleKey);
            tvSubtituloLecciones.setText("Progreso del módulo: " + percent + "%");
        }
    }

    private void abrirLeccion(int position) {
        if (sectionIds == null || sectionTitles == null) return;
        if (position < 0 || position >= sectionIds.size() || position >= sectionTitles.size()) return;

        String sectionId = sectionIds.get(position);
        String sectionTitle = sectionTitles.get(position);

        if (ModuleStructure.isPremiumSection(sectionId)) {
            if (!sesionManager.haySesion()) {
                Toast.makeText(this, "Inicia sesión para acceder a Premium", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, InicioSesion.class));
                return;
            }

            if (!PremiumManager.esPremium(this)) {
                Toast.makeText(this, "Esta lección forma parte de SENA Premium", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, PremiumActivity.class));
                return;
            }
        }

        Intent intent = new Intent(this, CategoriaListaActivity.class);
        intent.putExtra("MODE", CategoriaListaActivity.MODE_ITEMS);
        intent.putExtra("SECTION_ID", sectionId);
        intent.putExtra("SECTION_TITLE", sectionTitle);
        intent.putExtra("MODULE_KEY", moduleKey);
        startActivity(intent);
    }

    private class LeccionesAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return sectionTitles == null ? 0 : sectionTitles.size();
        }

        @Override
        public Object getItem(int position) {
            return sectionTitles.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = convertView;

            if (view == null) {
                view = LayoutInflater.from(LeccionesActivity.this)
                        .inflate(R.layout.item_leccion, parent, false);
            }

            TextView tvIcono = view.findViewById(R.id.tvIconoLeccion);
            TextView tvTitulo = view.findViewById(R.id.tvTituloLeccion);
            TextView tvDescripcion = view.findViewById(R.id.tvDescripcionLeccion);
            TextView tvEstado = view.findViewById(R.id.tvEstadoLeccion);

            String sectionTitle = sectionTitles.get(position);
            String sectionId = sectionIds.get(position);

            boolean premium = ModuleStructure.isPremiumSection(sectionId);
            boolean esPremiumUsuario = PremiumManager.esPremium(LeccionesActivity.this);

            int vistos = getSeenCountForSection(sectionId);
            int total = ModuleStructure.getItems(sectionId).size();

            if (tvIcono != null) {
                tvIcono.setText(premium ? "★" : "LSM");
            }

            if (tvTitulo != null) {
                tvTitulo.setText(sectionTitle);
            }

            if (tvDescripcion != null) {
                tvDescripcion.setText("Contenido visto: " + vistos + "/" + total);
            }

            if (tvEstado != null) {
                if (premium && !esPremiumUsuario) {
                    tvEstado.setText("Premium");
                } else if (total > 0 && vistos >= total) {
                    tvEstado.setText("Completada");
                } else {
                    tvEstado.setText("Disponible");
                }
            }

            return view;
        }
    }

    private int getSeenCountForSection(String sectionId) {
        int count = 0;

        List<ContenidoItem> items = ModuleStructure.getItems(sectionId);

        if (items == null) return 0;

        for (ContenidoItem item : items) {
            if (item != null && ModuleProgressManager.isSeen(this, moduleKey, item.getId())) {
                count++;
            }
        }

        return count;
    }
}