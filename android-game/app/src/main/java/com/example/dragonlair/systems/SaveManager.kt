package com.example.dragonlair.systems

import android.content.Context
import com.example.dragonlair.core.GameState
import com.example.dragonlair.model.GameSave
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class SaveManager(private val context: Context) {
    private val prefs = context.getSharedPreferences("dragon_lair_save", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true; prettyPrint = false }

    fun save(state: GameState) {
        val payload = GameSave(
            dragon = state.dragon,
            resources = state.resources,
            buildings = state.buildings,
            captives = state.captives,
            completedRaids = state.completedRaids,
            equippedPassives = state.equippedPassives,
            equippedActives = state.equippedActives,
            endlessUnlocked = state.endlessUnlocked,
            endlessHighWave = state.endlessHighWave,
            campaignComplete = state.campaignComplete,
            day = state.day,
            settings = state.settings,
            feedCount = state.feedCount,
        )
        prefs.edit().putString("save_json", json.encodeToString(payload)).apply()
    }

    fun load(): GameSave? {
        val raw = prefs.getString("save_json", null) ?: return null
        return runCatching { json.decodeFromString<GameSave>(raw) }.getOrNull()
    }

    fun clear() = prefs.edit().remove("save_json").apply()
    fun hasSave() = prefs.contains("save_json")
}
