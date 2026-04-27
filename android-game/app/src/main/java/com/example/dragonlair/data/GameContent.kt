package com.example.dragonlair.data

import com.example.dragonlair.model.Ability
import com.example.dragonlair.model.AbilityType
import com.example.dragonlair.model.Building
import com.example.dragonlair.model.CaptiveCharacter
import com.example.dragonlair.model.DragonStage
import com.example.dragonlair.model.Raid
import com.example.dragonlair.model.ResourceType

object GameContent {
    fun defaultBuildings() = listOf(
        Building("meadow", "Meadow", 1, 5, "Produces grass.", 40),
        Building("sheep_pen", "Sheep Pen", 1, 5, "Produces sheep.", 50),
        Building("wolf_den", "Wolf Den", 1, 5, "Produces wolves.", 60),
        Building("gold_mine", "Gold Mine", 1, 5, "Produces gold.", 55),
        Building("quarry", "Quarry", 1, 5, "Produces stone.", 55),
        Building("ember_shrine", "Ember Shrine", 0, 5, "Produces ember.", 80),
        Building("noble_chambers", "Noble Chambers", 1, 5, "Unlocks ability slots.", 100),
    )

    fun defaultRaids() = listOf(
        Raid("village", "Village Outskirts", "Militia and soldiers probe your cave.", DragonStage.HATCHLING, 30, mapOf(ResourceType.GOLD to 75f, ResourceType.STONE to 30f)),
        Raid("merchant", "Merchant Road", "A guarded caravan route.", DragonStage.YOUNG, 90, mapOf(ResourceType.GOLD to 140f), "aurelia"),
        Raid("forest", "Forest Kingdom", "Rangers guard ancient roots.", DragonStage.YOUNG, 130, mapOf(ResourceType.EMBER to 30f, ResourceType.GRASS to 120f), "sylvara"),
    )

    fun defaultCaptives() = listOf(
        CaptiveCharacter(
            "aurelia", "Aurelia", "Heir of the Trade Roads", "Merchant League", "merchant",
            Ability("royal_accountant", "Royal Accountant", AbilityType.PASSIVE, "+gold income over time", 0f, 0f),
            Ability("hoard_frenzy", "Hoard Frenzy", AbilityType.ACTIVE, "Attack scales with saved gold.", 45f, 15f),
            "She counts every coin and every favor."
        ),
        CaptiveCharacter(
            "sylvara", "Sylvara", "Heir of the Forest Court", "Verdant Court", "forest",
            Ability("razor_leaves", "Razor Leaves", AbilityType.PASSIVE, "Meadow fires leaf shards.", 0f, 0f),
            Ability("emerald_scales", "Emerald Scales", AbilityType.ACTIVE, "Damage reduction and regen.", 50f, 20f),
            "Her advice is calm, pointed, and suspiciously useful."
        ),
        CaptiveCharacter(
            "morwen", "Morwen", "Heir of the Bone Marsh", "Marrow Fens", "bone_marsh",
            Ability("beast_whisper", "Beast Whisper", AbilityType.PASSIVE, "Wolves produce faster.", 0f, 0f),
            Ability("terror_roar", "Terror Roar", AbilityType.ACTIVE, "Fear and stun wave.", 60f, 25f),
            "The torchlight seems colder when she smiles."
        ),
    )
}
