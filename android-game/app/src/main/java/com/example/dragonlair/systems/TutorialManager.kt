package com.example.dragonlair.systems

import com.example.dragonlair.core.GameState

data class TutorialStep(val id: String, val message: String, val completed: Boolean = false)

class TutorialManager {
    fun currentHint(state: GameState): String {
        if (!state.settings.tutorialEnabled) return ""
        return when {
            state.dragon.stage.name == "EGG" -> "Drag grass to the egg to help it grow."
            state.resources.get(com.example.dragonlair.model.ResourceType.SHEEP) < 2f -> "Sheep restore health. Save some before battle."
            state.dragon.stage.name == "YOUNG" -> "Raids are now available. Prepare before leaving the lair."
            else -> "Captured nobles grant powers. Equip one before hard battles."
        }
    }
}
