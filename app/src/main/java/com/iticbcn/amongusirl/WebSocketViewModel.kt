package com.iticbcn.amongusirl

import androidx.lifecycle.ViewModel
import com.google.gson.Gson

class WebSocketViewModel : ViewModel() {

    private val gson = Gson()

    // Llegim l'estat directament del Singleton (Repository)
    val isConnected = WebSocketRepository.isConnected
    val lastMessage = WebSocketRepository.lastMessage

    fun iniciarConnexio(serverUrl: String) {
        WebSocketRepository.iniciarConnexio(serverUrl)
    }

    private fun enviarMissatge(missatge: String) {
        WebSocketRepository.enviarMissatge(missatge)
    }

    // Exemple de com creem el JSON per fer un Login
    fun enviarAccioLogin(gameId: String, playerName: String, playerUid: String) {
        val player = PlayerInfo(nom = playerName, uid = playerUid)
        val loginMessage = ActionMessage(
            partidaId = gameId,
            id = 0,
            name = "login",
            jugador = player
        )

        val jsonString = gson.toJson(loginMessage)
        enviarMissatge(jsonString)
    }
}