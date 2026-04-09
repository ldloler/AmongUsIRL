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

    // Utilitzem SharedFlow per a "esdeveniments" (canviar de pantalla, mostrar errors).
    // Emetrà un Pair: el Boolean és l'estat (true=èxit) i l'String és el missatge.
    private val _loginResult = MutableSharedFlow<Pair<Boolean, String>>()
    val loginResult: SharedFlow<Pair<Boolean, String>> = _loginResult.asSharedFlow()

    init {
        // En crear el ViewModel, ens posem a escoltar el Repositori en segon pla
        viewModelScope.launch {
            WebSocketRepository.lastMessage.collect { jsonString ->
                if (jsonString.isNotEmpty()) {
                    try {
                        // El ViewModel s'encarrega de processar les dades
                        val resposta = gson.fromJson(jsonString, ServerResponse::class.java)

                        // Si l'ID és 0 (la teva resposta de Login)
                        if (resposta.id == 0) {
                            // Avisem a l'Activity passant-li l'status i el msg del teu servidor
                            _loginResult.emit(Pair(resposta.status, resposta.msg))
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

        val player = PlayerInfo(nom = playerName, uid = playerUid)
        val loginMessage = ActionMessage(
            partidaId = gameId,
            id = 0,
            name = "login",
            jugador = player
        )

        val jsonString = gson.toJson(loginMessage)
        WebSocketRepository.enviarMissatge(jsonString)
    }
}