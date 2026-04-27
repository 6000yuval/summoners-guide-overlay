package com.example.dragonlair.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.dragonlair.model.ResourceType

@Composable
fun GameScreen(vm: GameViewModel, navigate: (Screen) -> Unit) {
    val state by vm.state.collectAsState()
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF2C1D14)).padding(10.dp)) {
        HudView(vm)
        Box(modifier = Modifier.fillMaxWidth().weight(1f).padding(vertical = 8.dp)) {
            DragonCanvas(state.dragon.stage.name)
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            ResourceFeedButton("Feed Grass") { vm.feed(ResourceType.GRASS) }
            ResourceFeedButton("Feed Sheep") { vm.feed(ResourceType.SHEEP) }
            ResourceFeedButton("Feed Wolf") { vm.feed(ResourceType.WOLF) }
        }

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = { navigate(Screen.RaidMap) }) { Text("Raid") }
            Button(onClick = { navigate(Screen.Captives) }) { Text("Captives") }
            Button(onClick = { navigate(Screen.Settings) }) { Text("Settings") }
            Button(onClick = { vm.saveNow(); navigate(Screen.Menu) }) { Text("Menu") }
        }

        UpgradePanel(vm)
        Text("Tip: ${com.example.dragonlair.systems.TutorialManager().currentHint(state)}", color = Color.White)
    }
}

@Composable
private fun ResourceFeedButton(text: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.height(48.dp)) { Text(text) }
}

@Composable
fun DragonCanvas(stageLabel: String) {
    Card(Modifier.fillMaxSize()) {
        Canvas(Modifier.fillMaxSize().padding(12.dp)) {
            val c = center
            drawRect(Color(0xFF4D3427))
            when (stageLabel) {
                "EGG" -> drawCircle(Color(0xFFF0E5CF), radius = 80f, center = c)
                "HATCHLING" -> { drawCircle(Color(0xFFC63E2C), 70f, c); drawCircle(Color.Black, 8f, c.copy(x = c.x + 20f, y = c.y - 15f)) }
                "YOUNG" -> { drawCircle(Color(0xFFB53224), 95f, c); drawRect(Color(0xFFD64937), topLeft = c.copy(x = c.x - 130f, y = c.y - 20f), size = androidx.compose.ui.geometry.Size(80f, 35f)) }
                else -> { drawCircle(Color(0xFF8A2218), 110f, c); drawCircle(Color(0xFFFF7E3A), 10f, c.copy(x = c.x + 26f, y = c.y - 20f)) }
            }
        }
    }
}
