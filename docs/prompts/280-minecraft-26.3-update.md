# Pass 280: Minecraft 26.3 Update

Status: Completed
Date: 2026-12-23

## Prompt

mc-update 26.3

## Outcome

- Updated the Minecraft, mod, Fabric, NeoForge, Loom, ModDevGradle, and Gradle wrapper versions for Minecraft 26.3.
- Migrated removed `BlockState`, `BakedQuad.MaterialInfo`, vanilla registry factory, and NeoForge reload event APIs.
- Kept Fabric and NeoForge supported; no README change was needed because it contains no pinned Minecraft version.
- `GRADLE_USER_HOME=/tmp/fwportals-gradle JAVA_TOOL_OPTIONS='-Djava.io.tmpdir=/Users/vibes/dev/mc-forever-world-portals/build/tmp/java' ./gradlew clean build --console=plain` passed, including existing tests.
- Known limitation: no development client or server runtime smoke test was run.
