package com.example.dragonlair.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CaptiveScreen(vm: GameViewModel, navigate: (Screen) -> Unit) {
    val state by vm.state.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Captive Nobles")
        state.captives.forEach {
            Text("${it.name} - ${it.title} (${if (it.isUnlocked) "Unlocked" else "Locked"})")
            if (it.isUnlocked) Text("Passive: ${it.passiveAbility.name} | Active: ${it.activeAbility.name}")
        }
        Button(onClick = { navigate(Screen.Game) }) { Text("Back") }
    }
}
