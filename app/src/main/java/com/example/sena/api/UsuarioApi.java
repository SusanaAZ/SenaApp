package com.example.sena.api;

import com.example.sena.dto.UsuarioResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;

public interface UsuarioApi {

    @GET("api/usuarios/me")
    Call<UsuarioResponse> obtenerMiPerfil(@Header("Authorization") String authorization);
}