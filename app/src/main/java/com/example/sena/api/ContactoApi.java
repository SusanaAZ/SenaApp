package com.example.sena.api;

import com.example.sena.dto.ContactoRequest;
import com.example.sena.dto.MensajeResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ContactoApi {

    @POST("api/contacto")
    Call<MensajeResponse> enviarMensaje(@Body ContactoRequest request);
}