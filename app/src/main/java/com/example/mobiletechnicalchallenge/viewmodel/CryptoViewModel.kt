package com.example.mobiletechnicalchallenge.viewmodel

import android.graphics.ColorSpace.connect
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobiletechnicalchallenge.data.model.Crypto
import com.example.mobiletechnicalchallenge.data.repository.CryptoRepository
import com.example.mobiletechnicalchallenge.data.websocket.CryptoWebSocketListener
import com.example.mobiletechnicalchallenge.data.websocket.CryptoWebSocketManager
import kotlinx.coroutines.launch
import okhttp3.Response
import okhttp3.WebSocket
import org.json.JSONObject

class CryptoViewModel(private val repo: CryptoRepository) : ViewModel() {
    private val _coins = MutableLiveData<List<Crypto>>()
    val coins: LiveData<List<Crypto>> = _coins

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private var webSocketManager: CryptoWebSocketManager? = null

    fun fetchCoins() {
        viewModelScope.launch {
            _loading.value = true
            try {
                val response = repo.getTopCoins()
                _coins.value = response
                _error.value = null

                // Connect WebSocket setelah dapet list coin
                initWebSocket(response.map { it.symbol })

            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }

    private fun initWebSocket(symbols: List<String>) {
        webSocketManager = CryptoWebSocketManager(object : CryptoWebSocketListener() {
            override fun onMessage(webSocket: WebSocket, text: String) {
                try {
                    val json = JSONObject(text)
                    val type = json.optString("TYPE")
                    if (type != "5") return // skip pesan yang bukan harga

                    val symbol = json.optString("FROMSYMBOL")
                    val price = json.optDouble("PRICE").toString()
                    val change = json.optDouble("CHANGEPCT24HOUR").toString()

                    // Update LiveData coins
                    _coins.postValue(_coins.value?.map { coin ->
                        if (coin.symbol == symbol) coin.copy(current_price = price.toDouble(), price_change_percentage_24h = change.toDouble())
                        else coin
                    })
                } catch (e: Exception) {
                    Log.e("WebSocket", "Parse error: $e")
                }
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                Log.e("WebSocket", "Connection failed: ${t.message}")
            }
        }).apply {
            connect()
            subscribe(symbols)
        }
    }

    // Stop WebSocket saat ViewModel dihancurkan
    override fun onCleared() {
        super.onCleared()
        webSocketManager?.disconnect()
    }
}