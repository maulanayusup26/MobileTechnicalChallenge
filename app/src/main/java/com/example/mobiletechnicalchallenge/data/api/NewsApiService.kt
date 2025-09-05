package com.example.mobiletechnicalchallenge.data.api

import com.example.mobiletechnicalchallenge.data.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("data/v2/news/")
    suspend fun getNews(
        @Query("categories") symbol: String,
        @Query("api_key") apiKey: String = "YOUR_API_KEY"
    ): NewsResponse
}