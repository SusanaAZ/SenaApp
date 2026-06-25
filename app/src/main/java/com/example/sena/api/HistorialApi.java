package com.example.sena.api;

import com.example.sena.dto.HistorialResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;

public interface HistorialApi {

    @GET("api/historial/me")
    Call<List<HistorialResponse>> obtenerMiHistorial(@Header("Authorization") String authorization);
}