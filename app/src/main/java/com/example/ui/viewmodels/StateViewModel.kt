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

//We have improved the viewmodel structure than before and all the uiEvent can be
//handled from one place
sealed class UiEvent {
    data object Idle: UiEvent()
    sealed class UserInput {
        data class EnterUsername(val value: String) : UiEvent()
        data class EnterPassword(val value: String) : UiEvent()
    }
    sealed class Navigate{
        data object Home : UiEvent()
    }
    sealed class ButtonClick{
        data object SignIn : UiEvent()
    }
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
            is UiEvent.UserInput.EnterUsername -> {
                _state.update { it.copy(username = event.value) }
            }
            is UiEvent.UserInput.EnterPassword -> {
                _state.update { it.copy(password = event.value) }
            }
            is UiEvent.ButtonClick.SignIn -> {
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
                _event.send(UiEvent.Navigate.Home)
            } else {
                _event.send(UiEvent.ShowSnackBar("Invalid credentials."))
            }
        }
    }
}