package com.example.dragonlair

import com.example.dragonlair.core.GameState
import com.example.dragonlair.model.DragonStage
import com.example.dragonlair.model.ResourceType
import com.example.dragonlair.systems.BuildingSystem
import com.example.dragonlair.systems.CombatSystem
import com.example.dragonlair.systems.FeedResult
import com.example.dragonlair.systems.FeedingSystem
import com.example.dragonlair.systems.GrowthSystem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GameSystemsTest {
    @Test
    fun feedingGrassIncreasesMaxHp() {
        val state = GameState()
        state.resources.add(ResourceType.GRASS, 5f)
        FeedingSystem.feedDragon(ResourceType.GRASS, 1f, state)
        assertTrue(state.dragon.maxHp > 20f)
    }

    @Test
    fun feedingSheepHealsNotOverMax() {
        val state = GameState()
        state.dragon.currentHp = 1f
        state.resources.add(ResourceType.SHEEP, 5f)
        FeedingSystem.feedDragon(ResourceType.SHEEP, 1f, state)
        assertTrue(state.dragon.currentHp <= state.dragon.maxHp)
    }

    @Test
    fun feedingWolfIncreasesAttack() {
        val state = GameState()
        state.resources.add(ResourceType.WOLF, 3f)
        FeedingSystem.feedDragon(ResourceType.WOLF, 1f, state)
        assertTrue(state.dragon.attack > 0f)
    }

    @Test
    fun growthTriggersStageChange() {
        val state = GameState()
        state.dragon.growth = state.dragon.growthRequired
        GrowthSystem.checkGrowth(state)
        assertEquals(DragonStage.HATCHLING, state.dragon.stage)
    }

    @Test
    fun upgradeCostDeducted() {
        val state = GameState()
        val before = state.resources.get(ResourceType.GOLD)
        val ok = BuildingSystem.tryUpgrade("meadow", state)
        assertTrue(ok)
        assertTrue(state.resources.get(ResourceType.GOLD) < before)
    }

    @Test
    fun combatDamageRespectsArmor() {
        val combat = CombatSystem()
        assertEquals(1f, combat.calculateDamage(2f, 10f))
        assertEquals(5f, combat.calculateDamage(6f, 1f))
    }

    @Test
    fun feedingNeedsResources() {
        val result = FeedingSystem.feedDragon(ResourceType.GRASS, 999f, GameState())
        assertTrue(result is FeedResult.NotEnoughResource)
    }
}
