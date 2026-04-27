package com.example.dragonlair.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(vm: GameViewModel, navigate: (Screen) -> Unit) {
    val state by vm.state.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Settings")
        RowSwitch("Music", state.settings.musicOn)
        RowSwitch("Sound", state.settings.soundOn)
        RowSwitch("Vibration", state.settings.vibrationOn)
        RowSwitch("Reduce motion", state.settings.reduceMotion)
        RowSwitch("Larger buttons", state.settings.largerButtons)
        Button(onClick = { vm.resetSave() }) { Text("Reset Save") }
        Button(onClick = { navigate(Screen.Menu) }) { Text("Back") }
    }
}

@Composable
private fun RowSwitch(label: String, checked: Boolean) {
    androidx.compose.foundation.layout.Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label)
        Switch(checked = checked, onCheckedChange = {})
    }
}
