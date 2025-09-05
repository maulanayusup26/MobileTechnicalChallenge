package com.example.mobiletechnicalchallenge.data.websocket

import android.util.Log
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okio.ByteString

class CryptoWebSocketManager(
    private val listener: CryptoWebSocketListener
) {
    private val client = OkHttpClient()
    private var webSocket: WebSocket? = null

    fun connect() {
        val request = Request.Builder()
            .url("wss://streamer.cryptocompare.com/v2?api_key=a13e4e1932d1bbe0c6d15e3a3b7ad46fb3e497ee2e5cfafe0939faf928108cae") // ganti API key lo
            .build()
        webSocket = client.newWebSocket(request, listener)
    }

    fun subscribe(symbols: List<String>) {
        val subRequest = """
            {
              "action": "SubAdd",
              "subs": [${symbols.joinToString { "\"5~CCCAGG~$it~USDT\"" }}]
            }
        """.trimIndent()
        webSocket?.send(subRequest)
    }

    fun disconnect() {
        webSocket?.close(1000, "Closing WebSocket")
        client.dispatcher.executorService.shutdown()
    }
}

abstract class CryptoWebSocketListener : WebSocketListener() {
    override fun onOpen(webSocket: WebSocket, response: Response) {
        Log.d("WebSocket", "Connectedes")
    }

    override fun onMessage(webSocket: WebSocket, text: String) {
        Log.d("WebSocket", "Message: $text")
    }

    override fun onMessage(webSocket: WebSocket, bytes: ByteString) {
        Log.d("WebSocket", "Message bytes: ${bytes.hex()}")
    }

    override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
        Log.e("WebSocket", "Error: ${t.message}")
    }
}