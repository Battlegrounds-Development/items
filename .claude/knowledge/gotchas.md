# Gotchas

Line numbers are for `main` unless a PR is named.

## Targeting
- **`AbstractTargetingItem` resets its range after every throw.** `getActivationLocation` uses `defaultRange`, then sets it back to 50 (`model/AbstractTargetingItem.java:35-37`). A subclass that passes a custom range to the constructor (`:22`) only gets it for the first throw. The items are single shared instances, so the field is shared by every player too. Don't mutate it per call; pass a range to `getTargetBlock` instead.
- **The "no target" branch never runs.** `getTargetBlock(null, range)` never returns null: past the range it returns the air block at max distance, so `return null` (`AbstractTargetingItem.java:41`) and "No valid target found within range!" (`manager/ItemManager.java:92`) are dead. Throwing at the sky aims at a point 50 blocks away; the grenade explodes there.
- `getTargetBlock(null, ...)` treats only air as transparent: water, tall grass and glass panes stop the ray.
- The grenade has no projectile: the explosion happens instantly at the target block (`item/GrenadeItem.java:57`), up to 50 blocks away, and hurts the thrower if they're in range.

## Items and identification
- Items are recognised only by the PDC string under core's `NamespaceService.getCustomItemKey()` (`ItemManager.java:54-60`). Display name, material and lore don't matter. Other plugins that use the same core key share the namespace.
- Thrown entities carry the same key and id on the entity's PDC (`MolotovItem.java:75`, `TearGasItem.java:96`).
- `ItemListener` cancels the whole interact event (`listener/ItemListener.java:28`), so right-clicking a chest or door while holding an item throws the item instead of opening the block.
- `handleProjectile` removes one matching item with `removeItem` (`ItemManager.java:99`): it takes the first matching stack in the inventory, not necessarily the held one (same item, so harmless).
- `METADATA_KEY` constants in `MolotovItem` (`:23`) and `TearGasItem` (`:29`) are unused leftovers from metadata-based tagging.

## Trackers and fire
- Trackers are core `KeyedTickable`s keyed by the thrown entity's UUID; returning `true` from `tick()` ends them. They live on BGSCore's scheduler, not this plugin's.
- `MolotovTracker`'s failsafe is a literal `60` (`runnable/MolotovTracker.java:65`) while `TearGasTracker` uses `TearGasItem.FAILSAFE_DESPAWN_TICKS` (`TearGasTracker.java:39`); the two trackers duplicate their landing logic with slightly different stationary checks (block below vs velocity).
- Before #9: fire was removed only by a 60-tick `taskService.delay` (`MolotovTracker.java:86`), so fire lit just before a stop/disable stayed for good; fire was placed only on exactly `Material.AIR` (`:82`), so nothing in caves; thrown entities were persistent and came back as inert bottles after a chunk unload or restart.
- Thrown entities have `setPickupDelay(32767)` and are invulnerable (`MolotovItem.java:68`): if the tracker dies, nobody can pick them up or destroy them.

## Commands
- `/bgs item` goes straight to `ItemsBGSCommand.onCommand`; plugin.yml's `permission:` only guards `/itemsbgs`. Before #10 only `give` checked `itemsbgs.give`.
- `PluginYmlPermissionsTest` scans for `hasPermission("literal")` and fails if none is found, so keep permission checks as string literals, not constants.
- Tests build `ItemManager` with a `java.lang.reflect.Proxy` `NamespaceService` (after #10, `ItemsBGSCommandTest`); `core-api` is a `testImplementation` dependency for that.
