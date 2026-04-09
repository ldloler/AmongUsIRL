package com.iticbcn.amongusirl

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object WebSocketRepository {

    private var gestorWs: GestorWebSocket? = null

    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()

    private val _lastMessage = MutableStateFlow("")
    val lastMessage: StateFlow<String> = _lastMessage.asStateFlow()

    fun iniciarConnexio(serverUrl: String) {
        if (_isConnected.value || gestorWs != null) return

        gestorWs = GestorWebSocket(
            serverUrl = serverUrl,
            onReciveMessage = { message ->
                _lastMessage.value = message
            },
            onStatusChange = { connected ->
                _isConnected.value = connected
            }
        )
        gestorWs?.connectar()
    }

    fun enviarMissatge(missatge: String) {
        gestorWs?.enviarMissatge(missatge)
    }

    fun desconnectarGlobal() {
        gestorWs?.desconnectar()
        gestorWs = null
    }
}