package com.example.dragonlair.core

import com.example.dragonlair.systems.AbilitySystem
import com.example.dragonlair.systems.CombatSystem
import com.example.dragonlair.systems.GrowthSystem
import com.example.dragonlair.systems.ResourceSystem
import com.example.dragonlair.systems.SaveManager
import com.example.dragonlair.systems.WaveSystem

class GameLoop(private val saveManager: SaveManager) {
    private val resourceSystem = ResourceSystem()
    private val waveSystem = WaveSystem()
    private val combatSystem = CombatSystem()
    private val abilitySystem = AbilitySystem()
    private var saveTimer = 0f

    fun update(deltaSeconds: Float, state: GameState) {
        resourceSystem.update(deltaSeconds, state)
        waveSystem.update(deltaSeconds, state)
        combatSystem.update(deltaSeconds, state)
        abilitySystem.update(deltaSeconds, state)
        GrowthSystem.checkGrowth(state)

        saveTimer += deltaSeconds
        if (saveTimer >= Balancing.autoSaveSeconds) {
            saveManager.save(state)
            saveTimer = 0f
        }
    }
}
