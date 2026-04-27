package com.example.dragonlair.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dragonlair.data.GameContent

@Composable
fun RaidMapScreen(vm: GameViewModel, navigate: (Screen) -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Raid Map")
        GameContent.defaultRaids().forEach { raid ->
            Card(Modifier.padding(vertical = 4.dp)) {
                Column(Modifier.padding(8.dp)) {
                    Text(raid.name)
                    Text(raid.description)
                    Button(onClick = { vm.startRaid(raid.id); navigate(Screen.Game) }) { Text("Start Raid") }
                }
            }
        }
        Button(onClick = { navigate(Screen.Game) }) { Text("Back") }
    }
}
