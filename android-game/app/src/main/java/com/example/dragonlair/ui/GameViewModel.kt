package com.example.dragonlair.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.dragonlair.core.GameLoop
import com.example.dragonlair.core.GameState
import com.example.dragonlair.data.GameContent
import com.example.dragonlair.model.GameSave
import com.example.dragonlair.model.ResourceType
import com.example.dragonlair.systems.BuildingSystem
import com.example.dragonlair.systems.FeedingSystem
import com.example.dragonlair.systems.SaveManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GameViewModel(private val saveManager: SaveManager) : ViewModel() {
    private val _state = MutableStateFlow(GameState())
    val state: StateFlow<GameState> = _state
    private val loop = GameLoop(saveManager)

    init {
        loadOrNew()
        viewModelScope.launch {
            var last = System.nanoTime()
            while (true) {
                val now = System.nanoTime()
                val delta = ((now - last) / 1_000_000_000f).coerceIn(0f, 0.1f)
                last = now
                loop.update(delta, _state.value)
                _state.value = _state.value.copy()
                delay(16)
            }
        }
    }

    private fun loadOrNew() {
        val save = saveManager.load()
        _state.value = if (save != null) save.toGameState() else GameState()
    }

    fun newGame() { _state.value = GameState(); saveManager.save(_state.value) }
    fun feed(type: ResourceType) { FeedingSystem.feedDragon(type, 1f, _state.value) }
    fun upgrade(id: String) { BuildingSystem.tryUpgrade(id, _state.value) }
    fun saveNow() = saveManager.save(_state.value)
    fun resetSave() { saveManager.clear(); _state.value = GameState() }

    fun startRaid(raidId: String) {
        val raid = GameContent.defaultRaids().find { it.id == raidId } ?: return
        _state.value.resources.add(ResourceType.GOLD, raid.rewards[ResourceType.GOLD] ?: 0f)
        _state.value.resources.add(ResourceType.STONE, raid.rewards[ResourceType.STONE] ?: 0f)
        _state.value.resources.add(ResourceType.EMBER, raid.rewards[ResourceType.EMBER] ?: 0f)
        _state.value.completedRaids.add(raid.id)
        raid.captiveUnlockId?.let { id -> _state.value.captives.find { it.id == id }?.isUnlocked = true }
    }

    companion object {
        fun factory(context: Context) = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return GameViewModel(SaveManager(context.applicationContext)) as T
            }
        }
    }
}

private fun GameSave.toGameState(): GameState = GameState(
    dragon = dragon,
    resources = resources,
    buildings = buildings,
    captives = captives,
    completedRaids = completedRaids,
    equippedPassives = equippedPassives,
    equippedActives = equippedActives,
    endlessUnlocked = endlessUnlocked,
    campaignComplete = campaignComplete,
    endlessHighWave = endlessHighWave,
    day = day,
    settings = settings,
    feedCount = feedCount,
)
