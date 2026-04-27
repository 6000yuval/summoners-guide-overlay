package com.example.dragonlair.model

import kotlinx.serialization.Serializable

@Serializable
data class SettingsState(
    var musicOn: Boolean = true,
    var soundOn: Boolean = true,
    var vibrationOn: Boolean = true,
    var reduceMotion: Boolean = false,
    var largerButtons: Boolean = false,
    var damageNumbersOn: Boolean = true,
    var tutorialEnabled: Boolean = true,
)

@Serializable
data class GameSave(
    val saveVersion: Int = 1,
    val dragon: DragonState,
    val resources: ResourceStore,
    val buildings: MutableMap<String, Building>,
    val captives: MutableList<CaptiveCharacter>,
    val completedRaids: MutableSet<String>,
    val equippedPassives: MutableList<String>,
    val equippedActives: MutableList<String>,
    val endlessUnlocked: Boolean,
    val endlessHighWave: Int,
    val campaignComplete: Boolean,
    val day: Int,
    val settings: SettingsState,
    val feedCount: Int,
)
