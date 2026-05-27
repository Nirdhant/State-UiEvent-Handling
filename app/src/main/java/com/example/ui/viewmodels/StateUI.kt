package com.example.ui.viewmodels

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun StateLoginScreen(
    viewModel: StateViewModel
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()
    val event by viewModel.event.collectAsState(initial = UiEvent.Idle)

    // Collect one-time side-effects from the ViewModel channel
    LaunchedEffect(event) {
        when (event) {
                is UiEvent.Navigate.Home -> {
                    Toast.makeText(context, "Login Successful! Navigating...", Toast.LENGTH_SHORT).show()
                }
                is UiEvent.ShowSnackBar -> {
                    Toast.makeText(context, (event as UiEvent.ShowSnackBar).message, Toast.LENGTH_SHORT).show()
                }
                else -> {}
            }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Structured State Login",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = state.username,
                onValueChange = { viewModel.onEvent(UiEvent.UserInput.EnterUsername(it)) },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isLoading
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = state.password,
                onValueChange = { viewModel.onEvent(UiEvent.UserInput.EnterPassword(it)) },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isLoading
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (state.isLoading) {
                CircularProgressIndicator()
            } else {
                Button(
                    onClick = { viewModel.onEvent(UiEvent.ButtonClick.SignIn) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("LOG IN")
                }
            }
        }
    }
}
