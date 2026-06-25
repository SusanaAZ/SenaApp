package com.example.sena.api;

import com.example.sena.dto.ProgresoResponse;
import com.example.sena.dto.SumarPuntosRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface ProgresoApi {

    @GET("api/progreso/me")
    Call<ProgresoResponse> obtenerMiProgreso(@Header("Authorization") String authorization);

    @POST("api/progreso/sumar-puntos")
    Call<ProgresoResponse> sumarPuntos(
            @Header("Authorization") String authorization,
            @Body SumarPuntosRequest request
    );
}