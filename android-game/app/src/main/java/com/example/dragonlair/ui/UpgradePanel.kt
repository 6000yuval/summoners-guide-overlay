package com.example.dragonlair.ui

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UpgradePanel(vm: GameViewModel) {
    val state by vm.state.collectAsState()
    Row(modifier = Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 8.dp)) {
        state.buildings.values.forEach { b ->
            Button(onClick = { vm.upgrade(b.id) }, modifier = Modifier.padding(end = 8.dp)) {
                Text("${b.name} L${b.level}")
            }
        }
    }
}
