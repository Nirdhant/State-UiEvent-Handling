package com.example.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.ui.ui.theme.UITheme
import com.example.ui.viewmodels.ComposeLoginScreen
import com.example.ui.viewmodels.ComposeViewModel
import com.example.ui.viewmodels.StateViewModel

class MainActivity : ComponentActivity() {
    private val composeViewModel by viewModels<ComposeViewModel>()
    private val stateViewModel by viewModels<StateViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UITheme {
                //LoginScreen()
                //LoginScreenComposable2()
                   ComposeLoginScreen(composeViewModel)
                  //StateLoginScreen(stateViewModel)

            }
        }
    }
}
