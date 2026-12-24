# Pass 300: Fix CurseForge Environment Metadata

Status: Completed
Date: 2026-12-23

## Prompt

Fix the release target after CurseForge rejected the Fabric and NeoForge artifacts with error 1021: “You must select at least one version from the environment group of versions.” Compare with `~/dev/mc-copper-hopper/Justfile` and follow its `just release` target as an example. The current project is back on Minecraft 26.3; do not preserve the 26.4 update.

## Outcome

- Added Client and Server environment metadata to both Fabric and NeoForge CurseForge upload tasks; left the release target and Minecraft 26.3 version properties unchanged.
- `./gradlew clean build --console=plain` passed, including existing tests. No CurseForge publish was run.
- `git diff --check` passed.
- Duplicate CurseForge version slug messages were not reproduced because verification intentionally did not publish.
