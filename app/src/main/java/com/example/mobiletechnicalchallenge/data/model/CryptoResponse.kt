package com.example.mobiletechnicalchallenge.data.model

data class CryptoResponse(
    val Data: List<CryptoData>
)

data class CryptoData(
    val CoinInfo: CoinInfo,
    val RAW: RawData
)

data class CoinInfo(
    val Id: String,
    val Name: String,
    val FullName: String
)

data class RawData(
    val USD: USDData
)

data class USDData(
    val PRICE: Double,
    val CHANGE24HOUR: Double
)
