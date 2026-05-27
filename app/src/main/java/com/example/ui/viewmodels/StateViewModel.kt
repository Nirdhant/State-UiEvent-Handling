package com.example.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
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

class StateViewModel : ViewModel() {
    private val _state = MutableStateFlow(AuthScreenState())
    val state: StateFlow<AuthScreenState> = _state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(stopTimeoutMillis = 5000),
        initialValue = AuthScreenState()
    )

    fun updateUsername(value: String) {
        _state.update { it.copy(username = value) }
    }

    fun updatePassword(value: String) {
        _state.update { it.copy(password = value) }
    }

    private fun updateIsLoading(value: Boolean) {
        _state.update { it.copy(isLoading = value) }
    }

    fun signIn(
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            updateIsLoading(true)
            delay(2000)
            updateIsLoading(false)

            if (_state.value.username == "ghj" && _state.value.password == "ghj") {
                onSuccess()
            } else {
                onError("Invalid credentials.")
            }
        }
    }
}