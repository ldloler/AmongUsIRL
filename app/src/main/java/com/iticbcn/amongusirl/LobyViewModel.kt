package com.iticbcn.amongusirl

import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import android.util.Log
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class LobyViewModel : ViewModel() {
    private val gson = Gson()

    val isConnected: StateFlow<Boolean> = WebSocketRepository.isConnected

    private val _loginResult = MutableSharedFlow<Triple<Boolean, String, List<User>>>()
    val loginResult: SharedFlow<Triple<Boolean, String, List<User>>> = _loginResult.asSharedFlow()

    init {
        // En crear el ViewModel, ens posem a escoltar el Repositori en segon pla
        viewModelScope.launch {
            WebSocketRepository.lastMessage.collect { jsonString ->
                if (jsonString.isNotEmpty()) {
                    try {
                        val resposta = gson.fromJson(jsonString, ServerResponse::class.java)

                        if (resposta.id == 0) {
                            _loginResult.emit(Triple(resposta.status, resposta.msg, resposta.jugadors))
                        }
                    } catch (e: Exception) {
                        Log.e("LoginViewModel", "Error llegint el JSON: $jsonString", e)
                    }
                }
            }
        }
    }

    fun iniciarConnexio(serverUrl: String) {
        WebSocketRepository.iniciarConnexio(serverUrl)
    }

    fun enviarAccioLogin(gameId: String, playerName: String, playerUid: String) {
        if (playerName.isBlank()) return
        PlayerInfo.name = playerName
        PlayerInfo.uid = playerUid
        val loginMessage = ActionMessage(
            partidaId = gameId,
            id = 0,
            name = "login",
            jugador = User(playerName, playerUid, true, "", esImpostor = false)
        )

        val jsonString = gson.toJson(loginMessage)
        WebSocketRepository.enviarMissatge(jsonString)
    }
}