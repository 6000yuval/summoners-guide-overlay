package com.example.dragonlair.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainMenuScreen(vm: GameViewModel, navigate: (Screen) -> Unit) {
    val state by vm.state.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("Dragon Lair: Captor's Rise", style = MaterialTheme.typography.headlineMedium)
        Text("The egg trembles. Something hungry dreams inside.")
        Button(onClick = { navigate(Screen.Game) }) { Text("Continue") }
        Button(onClick = { vm.newGame(); navigate(Screen.Game) }) { Text("New Game") }
        Button(onClick = { navigate(Screen.RaidMap) }) { Text("Endless Mode ${if (state.endlessUnlocked) "" else "(Locked)"}") }
        Button(onClick = { navigate(Screen.Achievements) }) { Text("Achievements") }
        Button(onClick = { navigate(Screen.Settings) }) { Text("Settings") }
        Button(onClick = { navigate(Screen.Credits) }) { Text("Credits") }
    }
}
