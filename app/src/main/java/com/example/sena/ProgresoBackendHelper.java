package com.example.sena;

import android.content.Context;
import android.widget.Toast;

import com.example.sena.api.ApiClient;
import com.example.sena.api.ProgresoApi;
import com.example.sena.dto.ProgresoResponse;
import com.example.sena.dto.SumarPuntosRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProgresoBackendHelper {

    public static void sumarPuntos(
            Context context,
            int puntos,
            String tipo,
            String titulo,
            String descripcion
    ) {
        SesionManager sesionManager = new SesionManager(context);

        if (!sesionManager.haySesion()) {
            Toast.makeText(context, "Inicia sesión para guardar tu progreso", Toast.LENGTH_SHORT).show();
            return;
        }

        ProgresoApi progresoApi = ApiClient.getRetrofit().create(ProgresoApi.class);

        SumarPuntosRequest request = new SumarPuntosRequest(
                puntos,
                tipo,
                titulo,
                descripcion
        );

        progresoApi.sumarPuntos(sesionManager.getBearerToken(), request).enqueue(new Callback<ProgresoResponse>() {
            @Override
            public void onResponse(Call<ProgresoResponse> call, Response<ProgresoResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(context, "+" + puntos + " XP guardados", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context, "No se pudo guardar el progreso", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ProgresoResponse> call, Throwable t) {
                Toast.makeText(context, "Sin conexión para guardar progreso", Toast.LENGTH_SHORT).show();
            }
        });
    }
}