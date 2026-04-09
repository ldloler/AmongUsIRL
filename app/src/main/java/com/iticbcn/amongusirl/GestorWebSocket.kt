package com.iticbcn.amongusirl

import android.util.Log
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener

class GestorWebSocket(
    private val serverUrl: String,
    private val onReciveMessage: (String) -> Unit, // Callback per enviar el text rebut al ViewModel
    private val onStatusChange: (Boolean) -> Unit    // Callback per informar si estem connectats
) : WebSocketListener() {

    private var webSocket: WebSocket? = null
    private val TAG = "GestorWebSocket"

    fun connectar() {
        val client = OkHttpClient()
        val peticio = Request.Builder().url(serverUrl).build()

        webSocket = client.newWebSocket(peticio, this)
        client.dispatcher.executorService.shutdown()
    }

    fun enviarMissatge(missatge: String) {
        webSocket?.send(missatge)
    }

    fun desconnectar() {
        webSocket?.close(1000, "Desconnectat per l'usuari")
    }

    // --- Mètodes de l'OkHttp WebSocketListener ---

    override fun onOpen(webSocket: WebSocket, response: Response) {
        Log.d(TAG, "Connexió oberta amb èxit")
        onStatusChange(true) // Avisem que estem connectats
    }

    override fun onMessage(webSocket: WebSocket, text: String) {
        Log.d(TAG, "Missatge rebut: $text")
        onReciveMessage(text) // Passem el missatge al ViewModel
    }

    override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
        webSocket.close(1000, null)
        onStatusChange(false)
    }

    override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
        onStatusChange(false)
    }

    override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
        Log.e(TAG, "Error de connexió: ${t.message}", t)
        onStatusChange(false)
    }
}