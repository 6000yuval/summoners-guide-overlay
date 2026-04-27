package com.example.dragonlair.systems

import com.example.dragonlair.core.Balancing
import com.example.dragonlair.core.GameState
import com.example.dragonlair.model.ResourceType

class ResourceSystem {
    fun update(delta: Float, state: GameState) {
        val meadow = state.buildings["meadow"]?.level ?: 1
        val sheepPen = state.buildings["sheep_pen"]?.level ?: 1
        val wolfDen = state.buildings["wolf_den"]?.level ?: 1
        val mine = state.buildings["gold_mine"]?.level ?: 1
        val quarry = state.buildings["quarry"]?.level ?: 1
        val shrine = state.buildings["ember_shrine"]?.level ?: 0

        add(ResourceType.GRASS, rate("meadow", meadow) * delta, state)
        add(ResourceType.SHEEP, rate("sheep_pen", sheepPen) * delta, state)
        val wolfRate = if (state.resources.get(ResourceType.SHEEP) > 0) rate("wolf_den", wolfDen) else rate("wolf_den", wolfDen) * 0.5f
        add(ResourceType.WOLF, wolfRate * delta, state)
        add(ResourceType.GOLD, rate("gold_mine", mine) * delta, state)
        add(ResourceType.STONE, rate("quarry", quarry) * delta, state)
        if (state.dragon.stage.ordinal >= 2) add(ResourceType.EMBER, rate("ember_shrine", shrine) * delta, state)

        state.dragon.currentHp = (state.dragon.currentHp + state.dragon.regenerationPerSecond * delta).coerceAtMost(state.dragon.maxHp)
    }

    private fun add(type: ResourceType, amount: Float, state: GameState) = state.resources.add(type, amount)
    private fun rate(id: String, level: Int) = Balancing.buildingProduction[id]?.get(level.coerceIn(0, 5)) ?: 0f
}
