package com.example.dragonlair.model

import kotlinx.serialization.Serializable

@Serializable
data class Building(
    val id: String,
    val name: String,
    var level: Int,
    val maxLevel: Int,
    val description: String,
    val baseCostGold: Int,
)
