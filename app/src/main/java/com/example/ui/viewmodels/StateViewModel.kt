package com.example.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// In the AuthenticationScreen UI, we can now replace the individual state observations
// with a single collection: val state by viewModel.state.collectAsState().
// This approach significantly cleans up the ViewModel, especially when scaling to
// handle many more screen states

data class AuthScreenState(
    val username: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)

sealed class UiEvent {
    data object Idle: UiEvent()
    data class EnterUsername(val value: String) : UiEvent()
    data class EnterPassword(val value: String) : UiEvent()
    data object SignIn : UiEvent()
    data object Navigate : UiEvent()
    data class ShowSnackBar(val message: String) : UiEvent()
}

class StateViewModel : ViewModel() {
    private val _state = MutableStateFlow(AuthScreenState())
    val state: StateFlow<AuthScreenState> = _state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(stopTimeoutMillis = 5000),
        initialValue = AuthScreenState()
    )

    private val _event = Channel<UiEvent>()
    val event = _event.receiveAsFlow()

    fun onEvent(event: UiEvent) {
        when (event) {
            is UiEvent.EnterUsername -> {
                _state.update { it.copy(username = event.value) }
            }
            is UiEvent.EnterPassword -> {
                _state.update { it.copy(password = event.value) }
            }
            is UiEvent.SignIn -> {
                signIn()
            }
            else -> {}
        }
    }

    private fun signIn() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            delay(2000)
            _state.update { it.copy(isLoading = false) }

            if (_state.value.username == "ghj" && _state.value.password == "ghj") {
                _event.send(UiEvent.Navigate)
            } else {
                _event.send(UiEvent.ShowSnackBar("Invalid credentials."))
            }
        }
    }
}