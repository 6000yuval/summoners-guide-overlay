package com.example.dragonlair.model

import kotlinx.serialization.Serializable

@Serializable
enum class DragonStage { EGG, HATCHLING, YOUNG, ADULT, ANCIENT }

@Serializable
data class DragonState(
    val name: String = "Embermaw",
    var stage: DragonStage = DragonStage.EGG,
    var currentHp: Float = 20f,
    var maxHp: Float = 20f,
    var attack: Float = 0f,
    var attackSpeed: Float = 1f,
    var growth: Float = 0f,
    var growthRequired: Float = 30f,
    var armor: Float = 0f,
    var regenerationPerSecond: Float = 0f,
    var fireBreathUnlocked: Boolean = false,
    var fearAuraUnlocked: Boolean = false,
    var alive: Boolean = true,
)
