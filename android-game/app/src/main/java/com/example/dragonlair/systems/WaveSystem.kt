package com.example.dragonlair.systems

import com.example.dragonlair.core.Balancing
import com.example.dragonlair.core.GameState

class WaveSystem {
    private val combat = CombatSystem()
    fun update(delta: Float, state: GameState) {
        if (state.inCombat) return
        state.waveTimer -= delta
        if (state.waveTimer <= 0f && state.dragon.stage.ordinal >= 1) {
            combat.startSimpleWave(state)
            state.waveTimer = Balancing.waveIntervalBase
        }
    }
}
