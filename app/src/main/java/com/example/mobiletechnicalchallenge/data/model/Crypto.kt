package com.example.mobiletechnicalchallenge.data.model

data class Crypto(
    val id: String,
    val symbol: String,
    val name: String,
    val current_price: Double,
    val price_change_percentage_24h: Double
)
