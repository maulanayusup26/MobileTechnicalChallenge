package com.example.mobiletechnicalchallenge.data.repository

import com.example.mobiletechnicalchallenge.data.api.RetrofitInstance

class CryptoRepository {
    suspend fun getTopCoins() = RetrofitInstance.api.getTopCoins()
}