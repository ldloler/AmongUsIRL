package com.iticbcn.amongusirl

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.delay

class LobyViewModel : ViewModel() {
    private val _state = MutableLiveData<JoinState>()
    val state: LiveData<JoinState> = _state

    suspend fun join(codi: String, nom: String) {
        // Mentrestant per provar.
        when (codi) {
            "1" -> _state.value = JoinState.Error
            "2" -> {
                _state.value = JoinState.Joining
                delay(1000)
                _state.value= JoinState.Joined
            }
            else -> _state.value = JoinState.Wait
        }
        // TODO: Connect to APIrest.
    }

}