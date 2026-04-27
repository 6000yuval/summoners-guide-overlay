package com.example.dragonlair.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vm: GameViewModel = viewModel(factory = GameViewModel.factory(this))
            val screen = remember { mutableStateOf(Screen.Menu) }
            AppRoot(vm, screen.value) { screen.value = it }
        }
    }
}
