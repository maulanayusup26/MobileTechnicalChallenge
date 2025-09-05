package com.example.mobiletechnicalchallenge.data.model

data class NewsResponse(
    val Data: List<NewsItem>
)

data class NewsItem(
    val id: String,
    val title: String,
    val url: String,
    val source: String,
    val body: String,
    val imageurl: String,
    val published_on: Long
)
