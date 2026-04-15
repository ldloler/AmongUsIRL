package com.iticbcn.amongusirl

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class GameViewModel: ViewModel() {
    private val gson = Gson()

    val isConnected: StateFlow<Boolean> = WebSocketRepository.isConnected

    private val _reportResult = MutableSharedFlow<Triple<Boolean, String, String>>()
    val reportResult: SharedFlow<Triple<Boolean, String, String>> = _reportResult.asSharedFlow()

    private val _killResult = MutableSharedFlow<Triple<Boolean, Boolean, String>>()
    val killResult: SharedFlow<Triple<Boolean, Boolean, String>> = _killResult.asSharedFlow()

    private val _emResult = MutableSharedFlow<Pair<Boolean, String>>()
    val emResult: SharedFlow<Pair<Boolean, String>> = _emResult.asSharedFlow()

    private val _sabotageResult = MutableSharedFlow<Pair<Boolean, String>>()
    val sabotageResult: SharedFlow<Pair<Boolean, String>> = _sabotageResult.asSharedFlow()

    init {
        // En crear el ViewModel, ens posem a escoltar el Repositori en segon pla
        viewModelScope.launch {
            WebSocketRepository.lastMessage.collect { jsonString ->
                if (jsonString.isNotEmpty()) {
                    try {
                        val resposta = gson.fromJson(jsonString, ServerResponse::class.java)

                        if (resposta.id == 2) {
                            _reportResult.emit(Triple(resposta.status, resposta.reporter, resposta.dead))
                        } else if (resposta.id == 3) {
                            _killResult.emit(Triple(resposta.status, resposta.userdied, resposta.msg))
                        } else if (resposta.id == 4) {
                            _emResult.emit(Pair(resposta.status, resposta.reporter))
                        } else if (resposta.id == 5) {
                            // TODO: Falta definir encara
                            _sabotageResult.emit(Pair(resposta.status, resposta.msg))
                        }
                    } catch (e: Exception) {
                        Log.e("LoginViewModel", "Error llegint el JSON: $jsonString", e)
                    }
                }
            }
        }
    }
}