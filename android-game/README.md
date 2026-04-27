# Dragon Lair: Captor's Rise (Android)

Original offline Android fantasy-management game prototype built with Kotlin + Jetpack Compose.

## Build & Run
1. Open `android-game/` in Android Studio (Ladybug+).
2. Let Gradle sync.
3. Run app module on Android 8.0+ (API 26).

## Implemented Systems
- Game loop ticking at ~60 FPS with periodic autosave.
- Dragon growth (Egg -> Hatchling -> Young -> Adult -> Ancient).
- Resource economy (grass, sheep, wolf, gold, stone, ember).
- Feeding effects for grass/sheep/wolf.
- Building upgrades with gold costs and production scaling.
- Basic wave trigger + simplified combat simulation.
- Raid map with rewards and captive unlocks.
- Captive nobles data + ability metadata.
- Local JSON save via SharedPreferences.
- Achievements and settings screens.
- Unit tests for core balancing logic.

## Known Limitations
- Combat visuals and enemy pathing are lightweight placeholders.
- Drag/drop interactions are approximated with quick action buttons in MVP.
- Ability cooldown/effects are partially stubbed.
- Endless modifiers/mutations are planned next.

## Where to tune balance
Edit `app/src/main/java/com/example/dragonlair/core/Balancing.kt`.

## Add new captives
Add entries in `app/src/main/java/com/example/dragonlair/data/GameContent.kt` under `defaultCaptives()`.

## Add raids
Add entries in `defaultRaids()` and unlock mapping via `captiveUnlockId`.

## Replace placeholder art
Replace Compose Canvas drawing in `ui/GameScreen.kt` and optionally move to sprite-backed renderer (`render/`).
