# RW Combat — Fabric 26.2

Client-side starter project with a dark purple menu (Right Shift) and a target HUD showing the entity under the crosshair, its health, and distance.

## Included
- Right Shift menu
- Dark purple menu UI
- Target HUD toggle
- Target name / health / distance toggles
- Display range adjustable from 1.0 to 6.0 blocks
- Critical-timing indicator setting (visual setting only)

This project does not automate attacks, attack through walls, or bypass server anti-cheat systems.

## Build
The GitHub Actions workflow builds the mod with JDK 25 and Gradle 9.5.1 on every push. Download the `rw-combat-fabric-26.2` artifact from the successful workflow run.

The local Gradle build output is in `build/libs/`.
