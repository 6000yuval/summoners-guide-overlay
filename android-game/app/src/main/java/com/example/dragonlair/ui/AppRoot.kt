package com.example.dragonlair.ui

import androidx.compose.runtime.Composable

@Composable
fun AppRoot(vm: GameViewModel, screen: Screen, navigate: (Screen) -> Unit) {
    when (screen) {
        Screen.Menu -> MainMenuScreen(vm, navigate)
        Screen.Game -> GameScreen(vm, navigate)
        Screen.RaidMap -> RaidMapScreen(vm, navigate)
        Screen.Captives -> CaptiveScreen(vm, navigate)
        Screen.Settings -> SettingsScreen(vm, navigate)
        Screen.Achievements -> AchievementsScreen(vm, navigate)
        Screen.Credits -> CreditsScreen(navigate)
    }
}
