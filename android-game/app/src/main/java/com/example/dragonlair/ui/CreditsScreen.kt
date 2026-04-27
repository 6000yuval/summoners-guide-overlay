package com.example.dragonlair.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CreditsScreen(navigate: (Screen) -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Dragon Lair: Captor's Rise")
        Text("Original spiritual fantasy-management game prototype.")
        Text("Placeholder art rendered with Compose Canvas shapes.")
        Button(onClick = { navigate(Screen.Menu) }) { Text("Back") }
    }
}
