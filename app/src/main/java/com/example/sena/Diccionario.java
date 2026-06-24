package com.example.sena;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Diccionario extends BaseActivity {

    private RecyclerView rvDiccionario;
    private Button btnRegresar;
    private DiccionarioAdapter adapter;
    private ArrayList<Senia> lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diccionario);
        setupGlobalChatButton();

        rvDiccionario = findViewById(R.id.rvDiccionario);
        btnRegresar = findViewById(R.id.btnRegresar);

        cargarDatos();

        adapter = new DiccionarioAdapter(this, lista);
        rvDiccionario.setLayoutManager(new LinearLayoutManager(this));
        rvDiccionario.setAdapter(adapter);

        btnRegresar.setOnClickListener(v -> finish());
    }

    private void cargarDatos() {
        lista = new ArrayList<>();

        lista.add(new Senia("Hola", buscarDrawable("hola")));
        lista.add(new Senia("Bien", buscarDrawable("bien")));
        lista.add(new Senia("Adiós", buscarDrawable("adios")));
        lista.add(new Senia("Gracias", buscarDrawable("gracias")));
        lista.add(new Senia("Perdón", buscarDrawable("perdon")));
        lista.add(new Senia("Mamá", buscarDrawable("lsm_mama")));
        lista.add(new Senia("Papá", buscarDrawable("lsm_papa")));
        lista.add(new Senia("Perro", buscarDrawable("lsm_perro")));
        lista.add(new Senia("Gato", buscarDrawable("lsm_gato")));
        lista.add(new Senia("Comida", buscarDrawable("lsm_comida")));
    }

    private int buscarDrawable(String nombre) {
        int resId = getResources().getIdentifier(nombre, "drawable", getPackageName());

        if (resId != 0) {
            return resId;
        }

        return android.R.drawable.ic_menu_gallery;
    }
}