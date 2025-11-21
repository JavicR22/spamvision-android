// network/SpamApiService.kt
package com.example.spamvision.network

import com.example.spamvision.data.SpamResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.POST

interface SpamApiService {
    @POST("/api/v1/analyze")  // ← Ruta actualizada
    suspend fun analyzeMessage(@Body request: MessageRequest): SpamResponse
}

data class MessageRequest(val mensaje: String)  // ← Cambio: "message" → "mensaje"

object RetrofitClient {
    // Para pruebas locales en emulador Android
    private const val BASE_URL = "http://192.168.1.8:8000"
    // Para dispositivo físico, usa tu IP local: "http://192.168.x.x:8000/"

    val apiService: SpamApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SpamApiService::class.java)
    }
}
