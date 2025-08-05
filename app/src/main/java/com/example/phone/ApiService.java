package com.example.phone;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public class ApiService {

    private static final String BASE_URL = "https://mayaglobalservices.in";

    public interface ApiInterface {
        @Headers("Content-Type: application/json")
        @POST("/mgsapi/api/login/mobileuserlogin")
        Call<ApiResponse> login(@Body LoginRequest request);
    }

    private static Retrofit retrofit;

    public static ApiInterface getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiInterface.class);
    }
}
