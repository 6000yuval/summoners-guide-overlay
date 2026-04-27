package com.example.dragonlair.core

import com.example.dragonlair.data.GameContent
import com.example.dragonlair.model.Building
import com.example.dragonlair.model.CaptiveCharacter
import com.example.dragonlair.model.DragonState
import com.example.dragonlair.model.ResourceStore
import com.example.dragonlair.model.SettingsState

data class GameState(
    val dragon: DragonState = DragonState(),
    val resources: ResourceStore = ResourceStore(),
    val buildings: MutableMap<String, Building> = GameContent.defaultBuildings().associateBy { it.id }.toMutableMap(),
    val captives: MutableList<CaptiveCharacter> = GameContent.defaultCaptives().toMutableList(),
    val completedRaids: MutableSet<String> = mutableSetOf(),
    val equippedPassives: MutableList<String> = mutableListOf(),
    val equippedActives: MutableList<String> = mutableListOf(),
    var endlessUnlocked: Boolean = false,
    var campaignComplete: Boolean = false,
    var endlessHighWave: Int = 0,
    var day: Int = 1,
    var inCombat: Boolean = false,
    var waveTimer: Float = Balancing.waveIntervalBase,
    var feedCount: Int = 0,
    var settings: SettingsState = SettingsState(),
)
