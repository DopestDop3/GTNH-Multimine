# MultiMine Fork for Minecraft 1.7.10 / GTNH

Current version: 0.1.2

This fork starts from AtomicStryker's MultiMine 1.5.4port1710 source on the [1.7.10 branch](https://github.com/AtomicStryker/atomicstrykers-minecraft-mods/tree/1.7.10/MultiMine). The [upstream changelog](https://github.com/AtomicStryker/atomicstrykers-minecraft-mods/blob/1.7.10/MultiMine/src/main/resources/changelog.txt) identifies that release as a backport of the current codebase to Minecraft 1.7.10. This fork aims to fix issues in that original backport while keeping it usable with standard Forge Minecraft and GregTech: New Horizons.

MultiMine keeps partial damage when you switch between blocks, shares mining progress with nearby players, and gradually heals damaged blocks over time. See the [upstream repository README](https://github.com/AtomicStryker/atomicstrykers-minecraft-mods/blob/1.7.10/README.md) and [AtomicStryker's website](https://atomicstryker.github.io/).

## Changes from the original 1.7.10 version

- Fix mining particles when returning to a block with cached partial progress.
- Spawn block-destruction particles before local block removal, preserving custom GTNH ore and host-stone data.
- Prevent duplicate break-particle and sound bursts when resuming a partially mined block.
- Use Forge's calculated block-break XP amount.
- Keep crack overlays synchronized with mining and healing progress; fix the regeneration queue and register tick/login handlers on the correct FML event bus.
- Add an in-game configuration screen for regeneration settings and optional debug logging to the FML log.
- Provide a standalone GTNH Gradle build. The 0.1.2 artifact is named MultimineForkForGTNH-0.1.2.jar.

## Install

Place the JAR in the mods folder of the target Minecraft instance. Remove older MultiMine fork JARs first to avoid loading duplicate versions.

## Build

This project uses the GTNH 1.7.10 Gradle setup. On Windows, run:

    .\gradlew.bat build

The generated mod JAR should appear in build/libs/.

## Testing

- Lightly tested with vanilla Minecraft 1.7.10 + Forge.
- Actively used in GTNH single-player.
- Multiplayer and dedicated-server testing is limited.

## Reporting issues

If you encounter a problem, please let me know. Include your Minecraft or GTNH version, steps to reproduce, and the relevant client or server log.

:warning:## AI assistance

This fork is vibe-coded with assistance from Codex Luna. DopestDop3 guides the project and performs the local builds and in-game testing.

## License and distribution

The original source is credited to AtomicStryker. Review [LICENSE-AtomicStryker.txt](LICENSE-AtomicStryker.txt) before redistributing the source or any compiled JAR. The included license restricts public distribution of compiled mod files.
