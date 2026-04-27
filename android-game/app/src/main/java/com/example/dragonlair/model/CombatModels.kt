package com.example.dragonlair.model

import kotlinx.serialization.Serializable

@Serializable
enum class EnemyType { MILITIA, SOLDIER, ARCHER, KNIGHT, SKELETON, PALADIN, CHAMPION }

@Serializable
data class Enemy(
    val id: String,
    val type: EnemyType,
    var currentHp: Float,
    val maxHp: Float,
    val attack: Float,
    val armor: Float,
    val speed: Float,
)

@Serializable
data class Raid(
    val id: String,
    val name: String,
    val description: String,
    val requiredStage: DragonStage,
    val recommendedPower: Int,
    val rewards: Map<ResourceType, Float>,
    val captiveUnlockId: String? = null,
)
