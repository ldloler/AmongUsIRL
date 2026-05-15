package com.iticbcn.amongusirl

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class VoteViewModel: ViewModel() {
    private val gson = Gson()

    private val _voteResult = MutableSharedFlow<Pair<Boolean, String>>()
    val voteResult: SharedFlow<Pair<Boolean, String>> = _voteResult.asSharedFlow()
    private val _finalPartidaResult = MutableSharedFlow<Pair<Boolean, String>>()
    val finalPartidaResult: SharedFlow<Pair<Boolean, String>> = _finalPartidaResult.asSharedFlow()

    init {
        // En crear el ViewModel, ens posem a escoltar el Repositori en segon pla
        viewModelScope.launch {
            WebSocketRepository.lastMessage.collect { jsonString ->
                if (jsonString.isNotEmpty()) {
                    try {
                        val resposta = gson.fromJson(jsonString, ServerResponse::class.java)

                        if (resposta.id == 6) {
                            _voteResult.emit(Pair(resposta.status, resposta.msg))
                        } else if (resposta.id == 10) {
                            _finalPartidaResult.emit(Pair(resposta.status, resposta.msg))
                        }
                    } catch (e: Exception) {
                        Log.e("LoginViewModel", "Error llegint el JSON: $jsonString", e)
                    }
                }
            }
        }
    }

    fun enviarAccioVote(gameId: String, playerName: String, vote: String) {
        if (playerName.isBlank()) return

        val loginMessage = ActionMessage(
            partidaId = gameId,
            id = 6,
            name = "Vote",
            reporter = playerName,
            vote = vote,
            jugador = User(playerName, PlayerInfo.uid, true, "", esImpostor = false)
        )

        val jsonString = gson.toJson(loginMessage)
        WebSocketRepository.enviarMissatge(jsonString)
    }
}