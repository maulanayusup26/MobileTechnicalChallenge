package com.example.mobiletechnicalchallenge.data.repository

import com.example.mobiletechnicalchallenge.data.api.NewsApiService
import com.example.mobiletechnicalchallenge.data.model.NewsItem
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NewsRepository {
    private val api = Retrofit.Builder()
        .baseUrl("https://min-api.cryptocompare.com/") // API CryptoCompare
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(NewsApiService::class.java)

    suspend fun fetchNews(symbol: String): List<NewsItem> {
        return api.getNews(symbol).Data
    }
}