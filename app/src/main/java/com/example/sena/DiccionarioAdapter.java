package com.example.sena;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class DiccionarioAdapter extends RecyclerView.Adapter<DiccionarioAdapter.ViewHolder> {

    private final Context context;
    private final List<Senia> lista;

    public DiccionarioAdapter(Context context, List<Senia> lista) {
        this.context = context;
        this.lista = lista != null ? lista : new ArrayList<>();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context ctx = context != null ? context : parent.getContext();

        View view = LayoutInflater.from(ctx)
                .inflate(R.layout.item_diccionario, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Senia senia = lista.get(position);

        String palabra = senia != null ? senia.getPalabra() : "";

        if (palabra == null || palabra.trim().isEmpty()) {
            palabra = "Seña";
        }

        if (holder.txtPalabra != null) {
            holder.txtPalabra.setText(palabra);
        }

        holder.itemView.setOnClickListener(v -> {
            if (senia == null) {
                Toast.makeText(v.getContext(), "No se pudo abrir esta seña", Toast.LENGTH_SHORT).show();
                return;
            }

            SeniaDialog dialog = new SeniaDialog(v.getContext(), senia);
            dialog.show();
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public void actualizarLista(List<Senia> nuevaLista) {
        lista.clear();

        if (nuevaLista != null) {
            lista.addAll(nuevaLista);
        }

        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtPalabra;

        ViewHolder(View itemView) {
            super(itemView);
            txtPalabra = itemView.findViewById(R.id.txtPalabra);
        }
    }
}