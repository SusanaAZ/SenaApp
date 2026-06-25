package com.example.sena;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient
{
    private static Retrofit retrofit;

    public static Retrofit getInstance()
    {
        if(retrofit==null)
        {
            retrofit=new Retrofit.Builder().baseUrl("https://alberto-des.northcentralus.cloudapp.azure.com")
                    .addConverterFactory(GsonConverterFactory.create()).build();
        }
        return retrofit;
    }
}
