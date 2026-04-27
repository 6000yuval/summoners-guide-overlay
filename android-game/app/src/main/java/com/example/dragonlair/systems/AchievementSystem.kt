package com.example.dragonlair.systems

import com.example.dragonlair.core.GameState

object AchievementSystem {
    fun achievements(state: GameState): List<Pair<String, Boolean>> = listOf(
        "First Meal" to (state.feedCount >= 1),
        "Hatch Day" to (state.dragon.stage.ordinal >= 1),
        "Bigger Cave Needed" to (state.dragon.stage.ordinal >= 2),
        "Ancient Hunger" to (state.dragon.stage.ordinal >= 4),
        "Hoarder" to (state.resources.get(com.example.dragonlair.model.ResourceType.GOLD) >= 5000f),
        "Impossible Appetite" to (state.feedCount >= 1000),
    )
}
