package com.example.sena;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class CategoriaListaActivity extends AppCompatActivity {

    public static final String MODE_SECTIONS = "SECTIONS";
    public static final String MODE_ITEMS = "ITEMS";

    private TextView tvTitulo;
    private ListView lvCategoria;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categoria_lista);

        inicializarVistas();
        cargarContenido();
        configurarEventos();
    }

    private void inicializarVistas() {
        tvTitulo = findViewById(R.id.tvTituloCategoria);
        lvCategoria = findViewById(R.id.lvCategoria);
        btnBack = findViewById(R.id.btnRegresarCategoria);
    }

    private void configurarEventos() {
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
    }

    private void cargarContenido() {
        Intent intent = getIntent();

        String mode = intent.getStringExtra("MODE");
        if (mode == null) mode = MODE_SECTIONS;

        /*
         * Compatibilidad:
         * Algunas clases antiguas mandan CATEGORY_KEY aunque ponen MODE_SECTIONS.
         * Si viene CATEGORY_KEY, realmente queremos abrir directamente los items.
         */
        String categoryKey = intent.getStringExtra("CATEGORY_KEY");
        String title = intent.getStringExtra("TITLE");

        if (categoryKey != null && !categoryKey.trim().isEmpty()) {
            mostrarItems(categoryKey, title);
            return;
        }

        if (MODE_ITEMS.equals(mode)) {
            String sectionId = intent.getStringExtra("SECTION_ID");
            String sectionTitle = intent.getStringExtra("SECTION_TITLE");
            mostrarItems(sectionId, sectionTitle);
        } else {
            String moduleKey = intent.getStringExtra("MODULE_KEY");
            mostrarSecciones(moduleKey);
        }
    }

    private void mostrarSecciones(String moduleKey) {
        if (moduleKey == null || moduleKey.trim().isEmpty()) {
            moduleKey = ModuleStructure.INTRO;
        }

        List<String> titles = ModuleStructure.getSectionTitles(moduleKey);
        List<String> ids = ModuleStructure.getSectionIds(moduleKey);

        if (tvTitulo != null) {
            tvTitulo.setText(getModuleTitle(moduleKey));
        }

        if (titles == null || ids == null || titles.isEmpty() || ids.isEmpty()) {
            mostrarListaVacia("No hay secciones disponibles");
            return;
        }

        lvCategoria.setAdapter(new TextoCardAdapter(titles, "Categoría"));

        lvCategoria.setOnItemClickListener((parent, view, position, id) -> {
            if (position < 0 || position >= ids.size()) return;

            Intent i = new Intent(this, CategoriaListaActivity.class);
            i.putExtra("MODE", MODE_ITEMS);
            i.putExtra("SECTION_ID", ids.get(position));
            i.putExtra("SECTION_TITLE", titles.get(position));
            startActivity(i);
        });
    }

    private void mostrarItems(String sectionId, String sectionTitle) {
        if (sectionId == null || sectionId.trim().isEmpty()) {
            Toast.makeText(this, "Sección no válida", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        if (tvTitulo != null) {
            tvTitulo.setText(sectionTitle != null && !sectionTitle.trim().isEmpty()
                    ? sectionTitle
                    : "Contenido");
        }

        List<ContenidoItem> items = ModuleStructure.getItems(sectionId);

        if (items == null || items.isEmpty()) {
            mostrarListaVacia("No hay contenido disponible");
            return;
        }

        List<String> titulos = mapTitles(items);
        lvCategoria.setAdapter(new TextoCardAdapter(titulos, "Seña"));

        lvCategoria.setOnItemClickListener((parent, view, position, id) -> {
            if (position < 0 || position >= items.size()) return;

            ContenidoItem item = items.get(position);

            Intent d = new Intent(this, DetalleContenidoActivity.class);
            d.putExtra("TITULO", item.getTitulo());
            d.putExtra("DESCRIPCION", item.getDescripcion());
            d.putExtra("IMAGEN_RES", item.getImageResName());
            startActivity(d);
        });
    }

    private void mostrarListaVacia(String mensaje) {
        List<String> vacio = new ArrayList<>();
        vacio.add(mensaje);

        lvCategoria.setAdapter(new TextoCardAdapter(vacio, "SENA"));
        lvCategoria.setOnItemClickListener(null);
    }

    private String getModuleTitle(String moduleKey) {
        moduleKey = moduleKey == null ? "" : moduleKey.trim().toUpperCase();

        switch (moduleKey) {
            case ModuleStructure.BASICO:
                return "Básico";

            case ModuleStructure.INTERMEDIO:
                return "Intermedio";

            case ModuleStructure.AVANZADO:
                return "Avanzado";

            case ModuleStructure.INTRO:
            default:
                return "Introducción";
        }
    }

    private List<String> mapTitles(List<ContenidoItem> items) {
        ArrayList<String> out = new ArrayList<>();

        if (items == null) return out;

        for (ContenidoItem item : items) {
            if (item != null) {
                out.add(item.getTitulo());
            }
        }

        return out;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    /*
     * Adapter visual programático.
     * Así no dependemos de que el XML del item se llame de cierta forma.
     * Usa los drawables que ya creamos para el diseño nuevo.
     */
    private class TextoCardAdapter extends BaseAdapter {

        private final List<String> datos;
        private final String etiqueta;

        TextoCardAdapter(List<String> datos, String etiqueta) {
            this.datos = datos;
            this.etiqueta = etiqueta;
        }

        @Override
        public int getCount() {
            return datos == null ? 0 : datos.size();
        }

        @Override
        public Object getItem(int position) {
            return datos.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            FrameLayout contenedor = new FrameLayout(CategoriaListaActivity.this);
            contenedor.setPadding(0, 0, 0, dp(10));

            android.widget.LinearLayout card = new android.widget.LinearLayout(CategoriaListaActivity.this);
            card.setOrientation(android.widget.LinearLayout.HORIZONTAL);
            card.setGravity(Gravity.CENTER_VERTICAL);
            card.setPadding(dp(16), dp(12), dp(14), dp(12));
            card.setBackgroundResource(getCardBackground(position));
            card.setElevation(dp(4));
            card.setClickable(true);
            card.setFocusable(true);

            FrameLayout.LayoutParams cardParams = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    dp(78)
            );
            card.setLayoutParams(cardParams);

            TextView badge = new TextView(CategoriaListaActivity.this);
            badge.setWidth(dp(46));
            badge.setHeight(dp(46));
            badge.setGravity(Gravity.CENTER);
            badge.setText(etiqueta == null || etiqueta.length() < 3 ? "LSM" : etiqueta.substring(0, 3).toUpperCase());
            badge.setTextColor(Color.WHITE);
            badge.setTextSize(11);
            badge.setTypeface(null, android.graphics.Typeface.BOLD);
            badge.setBackgroundResource(getIconBackground(position));

            TextView titulo = new TextView(CategoriaListaActivity.this);
            titulo.setText(datos.get(position));
            titulo.setTextColor(getTextColor(position));
            titulo.setTextSize(16);
            titulo.setTypeface(null, android.graphics.Typeface.BOLD);
            titulo.setMaxLines(2);
            titulo.setEllipsize(android.text.TextUtils.TruncateAt.END);

            android.widget.LinearLayout.LayoutParams tituloParams =
                    new android.widget.LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
            tituloParams.setMargins(dp(14), 0, dp(8), 0);
            titulo.setLayoutParams(tituloParams);

            TextView flecha = new TextView(CategoriaListaActivity.this);
            flecha.setText("→");
            flecha.setTextSize(22);
            flecha.setGravity(Gravity.CENTER);
            flecha.setTextColor(getTextColor(position));
            flecha.setTypeface(null, android.graphics.Typeface.BOLD);
            flecha.setWidth(dp(32));
            flecha.setHeight(dp(32));

            card.addView(badge);
            card.addView(titulo);
            card.addView(flecha);

            contenedor.addView(card);
            return contenedor;
        }

        private int getCardBackground(int position) {
            switch (position % 6) {
                case 0:
                    return R.drawable.bg_topic_card_green;
                case 1:
                    return R.drawable.bg_topic_card_blue;
                case 2:
                    return R.drawable.bg_topic_card_purple;
                case 3:
                    return R.drawable.bg_topic_card_yellow;
                case 4:
                    return R.drawable.bg_topic_card_teal;
                default:
                    return R.drawable.bg_topic_card_coral;
            }
        }

        private int getIconBackground(int position) {
            switch (position % 6) {
                case 0:
                    return R.drawable.bg_icon_green;
                case 1:
                    return R.drawable.bg_icon_blue;
                case 2:
                    return R.drawable.bg_icon_purple;
                case 3:
                    return R.drawable.bg_icon_yellow;
                case 4:
                    return R.drawable.bg_icon_teal;
                default:
                    return R.drawable.bg_icon_coral;
            }
        }

        private int getTextColor(int position) {
            switch (position % 6) {
                case 0:
                    return Color.parseColor("#14532D");
                case 1:
                    return Color.parseColor("#075985");
                case 2:
                    return Color.parseColor("#581C87");
                case 3:
                    return Color.parseColor("#92400E");
                case 4:
                    return Color.parseColor("#115E59");
                default:
                    return Color.parseColor("#9F1239");
            }
        }
    }
}