package com.example.dragonlair.systems

import com.example.dragonlair.core.Balancing
import com.example.dragonlair.core.GameState
import com.example.dragonlair.model.DragonStage

object GrowthSystem {
    fun checkGrowth(state: GameState) {
        while (state.dragon.growth >= state.dragon.growthRequired && state.dragon.stage != DragonStage.ANCIENT) {
            state.dragon.growth -= state.dragon.growthRequired
            stageUp(state)
        }
    }

    private fun stageUp(state: GameState) {
        state.dragon.stage = when (state.dragon.stage) {
            DragonStage.EGG -> DragonStage.HATCHLING
            DragonStage.HATCHLING -> DragonStage.YOUNG
            DragonStage.YOUNG -> DragonStage.ADULT
            DragonStage.ADULT -> DragonStage.ANCIENT
            DragonStage.ANCIENT -> DragonStage.ANCIENT
        }
        val stats = Balancing.stageStats[state.dragon.stage]!!
        state.dragon.maxHp = maxOf(state.dragon.maxHp, stats.first)
        state.dragon.attack = maxOf(state.dragon.attack, stats.second)
        state.dragon.currentHp = state.dragon.maxHp
        state.dragon.growthRequired = Balancing.growthByStage[state.dragon.stage]!!

        if (state.dragon.stage == DragonStage.ANCIENT) state.endlessUnlocked = true
    }
}
