package com.example.sena.api;

import com.example.sena.dto.CambiarPasswordRequest;
import com.example.sena.dto.LoginRequest;
import com.example.sena.dto.LoginResponse;
import com.example.sena.dto.MensajeResponse;
import com.example.sena.dto.RegistroRequest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface AuthApi {

    @POST("api/auth/registro")
    Call<LoginResponse> registrar(@Body RegistroRequest request);

    @POST("api/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("api/auth/logout")
    Call<MensajeResponse> logout(@Header("Authorization") String authorization);

    @POST("api/auth/cambiar-password")
    Call<MensajeResponse> cambiarPassword(
            @Header("Authorization") String authorization,
            @Body CambiarPasswordRequest request
    );
}