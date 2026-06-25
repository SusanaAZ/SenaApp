package com.example.sena;
import retrofit2.Call;
import retrofit2.http.POST;
import retrofit2.http.Body;
public interface ChatApi {

    @POST("/chat")
    Call<ChatResponse> sendMessage(@Body ChatRequest request);

}
