package com.example.dragonlair.systems

import com.example.dragonlair.core.GameState
import com.example.dragonlair.model.Enemy
import com.example.dragonlair.model.EnemyType
import com.example.dragonlair.model.ResourceType
import kotlin.math.max

class CombatSystem {
    var enemies: MutableList<Enemy> = mutableListOf()
    private var dragonCooldown = 0f

    fun startSimpleWave(state: GameState) {
        if (state.inCombat) return
        state.inCombat = true
        enemies = mutableListOf(
            Enemy("m1", EnemyType.MILITIA, 12f, 12f, 1f, 0f, 1f),
            Enemy("s1", EnemyType.SOLDIER, 30f, 30f, 4f, 1f, 1f),
            Enemy("a1", EnemyType.ARCHER, 20f, 20f, 3f, 0f, 1f),
        )
    }

    fun update(delta: Float, state: GameState) {
        if (!state.inCombat) return
        dragonCooldown -= delta
        if (dragonCooldown <= 0f && enemies.isNotEmpty()) {
            val target = enemies.first()
            target.currentHp -= calculateDamage(state.dragon.attack, target.armor)
            dragonCooldown = 1f / state.dragon.attackSpeed
            if (target.currentHp <= 0f) {
                enemies.removeAt(0)
                state.resources.add(ResourceType.GOLD, 8f)
                state.resources.add(ResourceType.EMBER, 0.5f)
            }
        }

        if (enemies.isNotEmpty()) {
            val incoming = enemies.sumOf { it.attack.toDouble() }.toFloat() * delta * 0.3f
            state.dragon.currentHp -= max(1f, incoming - state.dragon.armor)
        }

        if (state.dragon.currentHp <= 0f) {
            state.dragon.currentHp = state.dragon.maxHp * 0.5f
            state.resources.add(ResourceType.GOLD, -state.resources.get(ResourceType.GOLD) * 0.1f)
            state.inCombat = false
            enemies.clear()
        } else if (enemies.isEmpty()) {
            state.inCombat = false
            state.day += 1
        }
    }

    fun calculateDamage(attack: Float, armor: Float): Float = max(1f, attack - armor)
}
