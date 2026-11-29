# GTNH MultiMine for Minecraft 1.7.10

This is a standalone working copy of the MultiMine source from AtomicStryker's
`1.7.10` branch, prepared for a GTNH-compatible build. The source is credited to
AtomicStryker; see [LICENSE-AtomicStryker.txt](LICENSE-AtomicStryker.txt) before
redistributing any builds.

The first targeted change fixes the client particle check for an already-known
partially mined block. The old code compared the update position with the same
block entry, so its “other player's block” branch could never run. The client
now compares against its current mining target and restores that target when
resuming cached progress.

## Build

This project uses the current GTNH 1.7.10 Gradle setup. On Windows, run:

```powershell
.\gradlew.bat build
```

The generated mod jar should appear in `build/libs/`.

## Status

This is a local prototype. It has not yet been built or tested in a GTNH client
or server. In particular, test repeated mining on multiple blocks, resuming a
previously damaged block, and multiplayer particle updates before treating it
as a release.

The source license has nonstandard restrictions on distributing compiled mod
files. Get written permission from the original author before publishing a jar
outside the distribution channels allowed by that license.
