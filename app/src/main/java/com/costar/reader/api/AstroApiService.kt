package com.costar.reader.api

import com.costar.reader.logic.CoStarReading
import retrofit2.http.Body
import retrofit2.http.POST

data class AstroInterpretation(val message: String)

interface AstroApiService {
    @POST("interpret")
    suspend fun interpretReading(@Body reading: CoStarReading): AstroInterpretation
}