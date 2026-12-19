# BGSItems

[![CI](https://github.com/Battlegrounds-Development/items/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Battlegrounds-Development/items/actions/workflows/ci.yml)
[![Latest release](https://img.shields.io/github/v/release/Battlegrounds-Development/items?sort=semver&display_name=tag)](https://github.com/Battlegrounds-Development/items/releases/latest)
[![Downloads](https://img.shields.io/github/downloads/Battlegrounds-Development/items/total)](https://github.com/Battlegrounds-Development/items/releases)
![Paper](https://img.shields.io/badge/Paper-1.21.8-blue)
![Java](https://img.shields.io/badge/Java-21-orange)

Throwable combat items for the Battlegrounds server: **molotovs**, **tear gas** canisters and **grenades**, scheduled and wired through BGSCore.

## Download

**[⬇ Download the latest release](https://github.com/Battlegrounds-Development/items/releases/latest)**: grab `BGSItems-<version>.jar` from the release's Assets.

- Release candidates (`-rc.N`) are listed on the [Releases page](https://github.com/Battlegrounds-Development/items/releases) as pre-releases.
- Every pull request's CI run also attaches a test jar; the link is in the PR's "BGS CI" comment.
- Release jars carry [build provenance](https://github.com/Battlegrounds-Development/items/attestations). Verify with `gh attestation verify <jar> -R Battlegrounds-Development/items`.

## Requirements

| | Version |
|---|---|
| Server | Paper 1.21.8 |
| Java | 21 |
| [BGSCore](https://github.com/Battlegrounds-Development/core/releases/latest) | 1.0.0+ |

## Installation

1. Install the plugins listed under Requirements.
2. Drop `BGSItems-<version>.jar` into `plugins/` and restart the server.
3. No config files: the items (`molotov`, `teargas`, `grenade`) are registered on startup.

## Commands & permissions

| Command | Permission | Description |
|---|---|---|
| `/itemsbgs` | `itemsbgs.give` (default: op) | Shows usage and the list of item ids. |
| `/itemsbgs give <player> <item_id> [amount]` | `itemsbgs.give` (default: op) | Gives a player `molotov`, `teargas` or `grenade`. |
| `/bgs item give <player> <item_id> [amount]` | `itemsbgs.give` | Same command, registered under BGSCore's `/bgs` router. |

`molotovgrenades.give` (the old permission name) is still declared as a parent of `itemsbgs.give`, so existing grants keep working.

## Building from source

```bash
export GITHUB_TOKEN=$(gh auth token)   # GitHub Packages needs a token with read:packages, even for public packages
./gradlew build                        # jar in build/libs/
```

The build uses the shared [BGS Gradle conventions](https://github.com/Battlegrounds-Development/build-logic/blob/main/docs/gradle-conventions.md).

## Releasing

Versions come only from git tags (SemVer). On `main`:

```bash
git tag v1.2.0 && git push origin v1.2.0        # or v1.2.0-rc.1 for a release candidate
```

CI builds, tests, attaches the jar to a GitHub Release, and attests its provenance.
