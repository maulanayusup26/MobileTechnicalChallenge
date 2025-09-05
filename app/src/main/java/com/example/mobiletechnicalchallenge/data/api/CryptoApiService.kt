package com.example.mobiletechnicalchallenge.data.api

import com.example.mobiletechnicalchallenge.data.model.CryptoResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CryptoApiService {
    @GET("toplist")
    suspend fun getTopCryptos(
        @Query("limit") limit: Int = 50
    ): Response<CryptoResponse>
    @GET("coins")
    suspend fun getTopCoins(): CryptoResponse
}