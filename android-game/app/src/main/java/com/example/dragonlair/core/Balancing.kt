package com.example.dragonlair.core

import com.example.dragonlair.model.DragonStage

object Balancing {
    val growthByStage = mapOf(
        DragonStage.EGG to 30f,
        DragonStage.HATCHLING to 100f,
        DragonStage.YOUNG to 250f,
        DragonStage.ADULT to 600f,
        DragonStage.ANCIENT to 1500f,
    )

    val stageStats = mapOf(
        DragonStage.EGG to Pair(20f, 0f),
        DragonStage.HATCHLING to Pair(40f, 3f),
        DragonStage.YOUNG to Pair(100f, 8f),
        DragonStage.ADULT to Pair(220f, 20f),
        DragonStage.ANCIENT to Pair(500f, 45f),
    )

    val buildingProduction = mapOf(
        "meadow" to listOf(0f, 0.2f, 0.5f, 1f, 2f, 4f),
        "sheep_pen" to listOf(0f, 0.05f, 0.12f, 0.25f, 0.45f, 0.8f),
        "wolf_den" to listOf(0f, 0.02f, 0.06f, 0.12f, 0.22f, 0.4f),
        "gold_mine" to listOf(0f, 0.2f, 0.5f, 1.2f, 2.5f, 5f),
        "quarry" to listOf(0f, 0.08f, 0.2f, 0.45f, 0.8f, 1.2f),
        "ember_shrine" to listOf(0f, 0.02f, 0.05f, 0.1f, 0.2f, 0.35f),
    )

    fun buildingUpgradeCost(level: Int): Int = (20 * level * level) + 30
    const val autoSaveSeconds = 10f
    const val waveIntervalBase = 180f
}
