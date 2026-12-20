# BGSItems (items)

Paper 1.21.8 plugin (Java 21) for Battlegrounds: throwable special items — **molotov**, **teargas** and **grenade**.
Players right-click the item to throw it at the block they look at. Admins give items with
`/itemsbgs give <player> <item_id> [amount]` or `/bgs item give ...` (permission `itemsbgs.give`, ops only).
Depends on BGSCore (`core-api`: events, tasks, commands, namespaced keys). No config files and no stored data.

## Build and test
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
export GITHUB_ACTOR=<github-user> GITHUB_TOKEN=$(gh auth token)   # core-api comes from GitHub Packages
./gradlew build    # compile, JUnit 5 + MockBukkit tests, Checkstyle, plugin.yml checks
```

## Knowledge files
- `.claude/knowledge/architecture.md` — classes, core-api services, item flow, threading, lifecycle
- `.claude/knowledge/decisions.md` — owner decisions and confirmed behaviours
- `.claude/knowledge/gotchas.md` — pitfalls with file:line
- `.claude/knowledge/conventions.md` — org-wide conventions (same in every repo)
