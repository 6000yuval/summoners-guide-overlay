package com.example.dragonlair.model

import kotlinx.serialization.Serializable

@Serializable
enum class AbilityType { PASSIVE, ACTIVE }

@Serializable
data class Ability(
    val id: String,
    val name: String,
    val type: AbilityType,
    val description: String,
    val cooldownSeconds: Float,
    val emberCost: Float,
)

@Serializable
data class CaptiveCharacter(
    val id: String,
    val name: String,
    val title: String,
    val realm: String,
    val unlockRaidId: String,
    val passiveAbility: Ability,
    val activeAbility: Ability,
    val flavorText: String,
    var isUnlocked: Boolean = false,
)
