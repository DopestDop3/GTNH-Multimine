# MultiMine Fork for Minecraft 1.7.10 / GTNH

This fork starts from AtomicStryker's MultiMine 1.5.4port1710 source on the [1.7.10 branch](https://github.com/AtomicStryker/atomicstrykers-minecraft-mods/tree/1.7.10/MultiMine). The [upstream changelog](https://github.com/AtomicStryker/atomicstrykers-minecraft-mods/blob/1.7.10/MultiMine/src/main/resources/changelog.txt) describes 1.5.4port1710 as a backport of the current codebase to Minecraft 1.7.10. This fork aims to fix issues in that original backport while keeping it usable with standard Forge Minecraft and GTNH. See also the [upstream repository README](https://github.com/AtomicStryker/atomicstrykers-minecraft-mods/blob/1.7.10/README.md), [AtomicStryker's website](https://atomicstryker.github.io/), and the [original license](LICENSE-AtomicStryker.txt).

MultiMine lets players damage several blocks in parallel: partial damage is retained when switching targets, shared with nearby players, and gradually healed over time. This fork targets Minecraft 1.7.10 with Forge, including GregTech: New Horizons compatibility.

## Changes from AtomicStryker's 1.7.10 source

- Fix mining particles when returning to a block that already has cached partial progress.
- Spawn block-destruction particles before removing the block locally, so custom GTNH ore and host-stone data is still available to its particle handler.
- Prevent duplicate break-particle and sound bursts when resuming a partially mined block.
- Use Forge's calculated block-break XP amount.
- Keep crack overlays synchronized with partial-progress updates and gradual healing; fix the regeneration queue ordering and register tick/login handlers on the FML event bus so healing and login synchronization run.
- Add an in-game configuration screen for regeneration settings and optional debug logging to the FML log.
- Provide a standalone GTNH Gradle build. Jars use the MultimineForkForGTNH-<version>.jar naming pattern.

## Build

This project uses the GTNH 1.7.10 Gradle setup. On Windows, run:

    .\gradlew.bat build

The generated mod jar should appear in build/libs/.

## Testing

- Lightly tested with a vanilla Minecraft 1.7.10 + Forge setup.
- Actively used in GTNH single-player.

## License and distribution

The original source is credited to AtomicStryker. Review [LICENSE-AtomicStryker.txt](LICENSE-AtomicStryker.txt) before redistributing the source or any compiled jar. The included license restricts public distribution of compiled mod files.
