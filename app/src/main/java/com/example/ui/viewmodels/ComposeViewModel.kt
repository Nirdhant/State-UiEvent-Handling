package com.example.ui.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ComposeViewModel : ViewModel() {
    // In the ViewModel, we have three different variables or three different states here.
    // Besides that, there are also three functions which are used to update those same properties.
    // We don't need to use remember, because remember is only available within the composable scope,
    // and the ViewModel survives a configuration change by default, which means our state will be retained in such occasions.
    var username by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var isLoading by mutableStateOf(false)
        private set
    var user = mutableStateOf("")

    fun updateUsername(value: String) {
        username = value
    }

    fun updatePassword(value: String) {
        password = value
    }

    private fun updateIsLoading(value: Boolean) {
        isLoading = value
    }

    // We have two lambdas that we are exposing to our UI.
    fun signIn(
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            updateIsLoading(true)
            delay(2000)
            updateIsLoading(false)

            if (username == "test" && password == "123") {
                onSuccess()
            } else {
                onError("Invalid credentials.")
            }
        }
    }
    // In a real scenario, we would most likely have more than three states in our screen,
    // which means when we have more states to manage in your ViewModel, it's always a good idea
    // to create the new data class to hold all those states altogether.
}