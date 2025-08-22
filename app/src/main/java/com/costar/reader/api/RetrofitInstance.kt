package com.costar.reader.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    val api: AstroApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://tu-api.com/") // Sustituye por tu URL real de API
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AstroApiService::class.java)
    }
}