package com.example.dragonlair.systems

import com.example.dragonlair.core.GameState
import com.example.dragonlair.model.ResourceType
import kotlin.math.min

sealed class FeedResult {
    data object Success : FeedResult()
    data object NotEnoughResource : FeedResult()
    data object CannotFeedThis : FeedResult()
}

object FeedingSystem {
    fun feedDragon(resource: ResourceType, amount: Float, state: GameState): FeedResult {
        if (!state.resources.remove(resource, amount)) return FeedResult.NotEnoughResource

        when (resource) {
            ResourceType.GRASS -> {
                val hpGain = amount * (1f + (state.buildings["meadow"]?.level ?: 1) * 0.1f)
                state.dragon.maxHp += hpGain
                state.dragon.currentHp = min(state.dragon.maxHp, state.dragon.currentHp + hpGain * 0.25f)
                state.dragon.growth += amount
            }
            ResourceType.SHEEP -> {
                val heal = amount * (8f + (state.buildings["sheep_pen"]?.level ?: 1) * 2f)
                state.dragon.currentHp = min(state.dragon.maxHp, state.dragon.currentHp + heal)
                state.dragon.growth += amount * 2f
            }
            ResourceType.WOLF -> {
                val attackGain = amount * (1f + (state.buildings["wolf_den"]?.level ?: 1) * 0.25f)
                state.dragon.attack += attackGain
                state.dragon.growth += amount * 3f
            }
            else -> return FeedResult.CannotFeedThis
        }
        state.feedCount += amount.toInt()
        GrowthSystem.checkGrowth(state)
        return FeedResult.Success
    }
}
