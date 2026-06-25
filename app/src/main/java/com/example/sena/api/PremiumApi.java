package com.example.sena.api;

import com.example.sena.dto.PremiumRequest;
import com.example.sena.dto.PremiumResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface PremiumApi {

    @POST("/api/premium/activar")
    Call<PremiumResponse> activarPremium(
            @Header("Authorization") String token,
            @Body PremiumRequest request
    );

    @GET("/api/premium/estado")
    Call<PremiumResponse> obtenerEstadoPremium(
            @Header("Authorization") String token
    );
}