package com.example.sena.api;

import com.example.sena.dto.RankingResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface RankingApi {

    @GET("api/ranking")
    Call<List<RankingResponse>> obtenerRanking();
}