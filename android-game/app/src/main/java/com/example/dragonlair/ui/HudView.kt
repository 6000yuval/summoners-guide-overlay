package com.example.dragonlair.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun HudView(vm: GameViewModel) {
    val state by vm.state.collectAsState()
    Column {
        Text("${state.dragon.name} • ${state.dragon.stage}")
        Text("HP ${state.dragon.currentHp.toInt()}/${state.dragon.maxHp.toInt()}  ATK ${state.dragon.attack.toInt()}  Day ${state.day}")
        LinearProgressIndicator(progress = { (state.dragon.growth / state.dragon.growthRequired).coerceIn(0f, 1f) })
        Text("Gold ${state.resources.get(com.example.dragonlair.model.ResourceType.GOLD).toInt()} | Ember ${state.resources.get(com.example.dragonlair.model.ResourceType.EMBER).toInt()}")
    }
}
