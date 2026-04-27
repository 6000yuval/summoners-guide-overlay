package com.example.dragonlair.model

import kotlinx.serialization.Serializable

@Serializable
enum class ResourceType { GRASS, SHEEP, WOLF, GOLD, STONE, EMBER }

@Serializable
data class ResourceState(
    val amount: Float = 0f,
    val maxStorage: Float = 9999f,
    val productionRatePerSecond: Float = 0f,
)

@Serializable
data class ResourceStore(
    val amounts: MutableMap<ResourceType, Float> = mutableMapOf(
        ResourceType.GRASS to 0f,
        ResourceType.SHEEP to 0f,
        ResourceType.WOLF to 0f,
        ResourceType.GOLD to 75f,
        ResourceType.STONE to 25f,
        ResourceType.EMBER to 0f,
    )
) {
    fun get(type: ResourceType) = amounts[type] ?: 0f
    fun add(type: ResourceType, amount: Float) { amounts[type] = (get(type) + amount).coerceAtLeast(0f) }
    fun remove(type: ResourceType, amount: Float): Boolean {
        if (get(type) < amount) return false
        amounts[type] = get(type) - amount
        return true
    }
}
