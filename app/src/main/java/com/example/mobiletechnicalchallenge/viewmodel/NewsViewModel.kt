package com.example.mobiletechnicalchallenge.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.mobiletechnicalchallenge.data.model.NewsItem
import com.example.mobiletechnicalchallenge.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel(private val repository: NewsRepository) : ViewModel() {
    val news = MutableLiveData<List<NewsItem>>()
    val loading = MutableLiveData<Boolean>()
    val error = MutableLiveData<String?>()

    fun fetchNews(symbol: String) {
        viewModelScope.launch {
            loading.value = true
            try {
                val result = repository.fetchNews(symbol) // kirim symbol ke repo
                news.value = result
                error.value = null
            } catch (e: Exception) {
                error.value = e.message
            } finally {
                loading.value = false
            }
        }
    }
}

class NewsViewModelFactory(private val repository: NewsRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NewsViewModel::class.java)) {
            return NewsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
