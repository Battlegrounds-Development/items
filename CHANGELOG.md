# Changelog

> History of the Maven era; releases from 1.x Gradle onward are documented on [GitHub Releases](https://github.com/Battlegrounds-Development/items/releases).

All notable changes to this project will be documented in this file. See [commit-and-tag-version](https://github.com/absolute-version/commit-and-tag-version) for commit guidelines.

## [1.1.2](https://github.com/Battlegrounds-Development/items/compare/v1.1.1...v1.1.2) (2026-03-27)

## [1.1.1](https://github.com/Battlegrounds-Development/items/compare/v1.1.0...v1.1.1) (2026-03-27)

## 1.1.0 (2026-02-20)


### Features

* implement naked naming and automated versioning ([3c87088](https://github.com/Battlegrounds-Development/items/commit/3c8708841162a1d348d4081e6d2470654ba486f5))
* Molotov and teargas are using updated version of BGSCore. ([5fd93ed](https://github.com/Battlegrounds-Development/items/commit/5fd93edfb448c56b1f54f772261295071a41f769))
* Molotov uses BGSCore to schedule the task instead of bukkit directly ([bba2b3e](https://github.com/Battlegrounds-Development/items/commit/bba2b3e43579012532fb2d91e09ca20bb5b2a79f))
* removed all static references of plugin. Updated constructors and fields to use plugin appropriately. ([94ed4fa](https://github.com/Battlegrounds-Development/items/commit/94ed4fac156bd4fda51ccfdbf4ac6cae7cb93474))
* Removed bukkit listener and replaced with BGSCore listener. Added logic for it in item manager. ([669697a](https://github.com/Battlegrounds-Development/items/commit/669697a7e9a8b9fa25fca069d5f335230d545e4f))
* Updated names, lores, and messages to match bgs server conventions. ([772502a](https://github.com/Battlegrounds-Development/items/commit/772502a981d97e168a4a608f31ac63d98a117fca))
* Used BGSCore command router to support /bgs item command ([0eb8777](https://github.com/Battlegrounds-Development/items/commit/0eb8777762bc58f2bbb3bd9f2a771f6747dad44f))
