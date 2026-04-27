package com.example.dragonlair.systems

import com.example.dragonlair.core.Balancing
import com.example.dragonlair.core.GameState
import com.example.dragonlair.model.ResourceType

object BuildingSystem {
    fun tryUpgrade(buildingId: String, state: GameState): Boolean {
        val building = state.buildings[buildingId] ?: return false
        if (building.level >= building.maxLevel) return false
        val cost = Balancing.buildingUpgradeCost(building.level + 1).toFloat()
        if (!state.resources.remove(ResourceType.GOLD, cost)) return false
        building.level++
        return true
    }
}
