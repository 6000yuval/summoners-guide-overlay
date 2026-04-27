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
import com.example.dragonlair.systems.AchievementSystem

@Composable
fun AchievementsScreen(vm: GameViewModel, navigate: (Screen) -> Unit) {
    val state by vm.state.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Achievements")
        AchievementSystem.achievements(state).forEach { (name, done) ->
            Text("${if (done) "✅" else "⬜"} $name")
        }
        Button(onClick = { navigate(Screen.Menu) }) { Text("Back") }
    }
}
