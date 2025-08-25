package com.example.nasaphotoeveryday.data.remote

import com.example.nasaphotoeveryday.data.model.KatData
import retrofit2.http.GET
import retrofit2.http.Query

const val API_KEY = "live_eMNrFq10cq365LwKRwxXNx9OuOO7MhnaU614cTLhOzVOYmJCWYrLZku96JEUNAI8"
interface KatApiService {
    @GET("v1/images/search?random")
    suspend fun getKatImage(
        @Query("api_key") apiKey: String = API_KEY // Ключ по умолчанию
    ): List<KatData>
}