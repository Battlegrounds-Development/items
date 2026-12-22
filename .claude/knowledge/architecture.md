# Architecture

Package root: `src/main/java/me/remag501/item/`. Line numbers are for `main` unless a PR is named.

## Classes
| Class | Role |
|---|---|
| `ItemsPlugin` | Gets core services from `BGSApi`, builds `ItemManager`, registers the three items (`:59-61`), the listener and the command (`/itemsbgs` and `/bgs item`, `:49`). `onDisable` only logs (after #9 it also clears pending Molotov fire). |
| `manager/ItemManager` | Registry `id -> CustomItem` (`:25`). Creates item stacks and stamps the id into the item's PDC under core's `NamespaceService.getCustomItemKey()`. `getCustomItemId(ItemStack)` reads it back. `handleProjectile` (`:89`) asks the item for a target, removes one item from the inventory and calls `onThrow`. |
| `listener/ItemListener` | One core `EventService` subscription on `PlayerInteractEvent` (`:15`): right-click with an item whose PDC has a custom-item id → cancels the event and runs `handleProjectile` (or `onActivate` for non-projectile items; there are none today). No permission: any player can use an item they hold. |
| `command/ItemsBGSCommand` | `give` and `help` subcommands plus tab completion. Same executor for `/itemsbgs` and `/bgs item`. |
| `model/CustomItem` | Interface: `getId`, `getItem(amount)`, `onActivate(player)`. |
| `model/ProjectileItem` | `CustomItem` with `getActivationLocation(player)` (target) and `onThrow(player, target)`. |
| `model/AbstractTargetingItem` | Base for all three items: target = `player.getTargetBlock(null, defaultRange)` centre, range 50. |
| `item/GrenadeItem` | `grenade` (cobblestone). Instant non-destructive explosion, power 2, at the target block (`:57`). No projectile, no task. |
| `item/MolotovItem` | `molotov` (redstone torch). Throws an orange splash-potion `Item` entity (velocity ×1.5, +0.3 Y) and starts `MolotovTracker` (`:66-79`). |
| `item/TearGasItem` | `teargas` (glass bottle). Throws a glass-bottle `Item` entity (velocity ×0.9, +0.1 Y) and starts `TearGasTracker` (`:81-101`). Also holds the tracker's timing constants. |
| `runnable/MolotovTracker` | Core `KeyedTickable` keyed by the thrown entity's UUID, type `molotov_tracker`. When the item lands (or after 60 ticks) it lights fire on air blocks above solid ground in a 5×5 square (`FIRE_RADIUS = 2`) and removes each fire after 60 ticks with `taskService.delay` (`:86`). |
| `runnable/TearGasTracker` | `KeyedTickable`, type `teargas_tracker`. When the item stops (velocity² < 0.005 for 2 ticks) or after 60 ticks, spawns an `AreaEffectCloud`: 10 s, radius 3 shrinking 0.01/tick, Poison I + Nausea for 4 s, grey smoke. |

## Item flow
1. Admin gives the stack: `ItemManager.createItemStack(id, amount)` → PDC id.
2. Player right-clicks → `ItemListener` → `ItemManager.handleProjectile`.
3. Target = block in the crosshair within 50 blocks → one item removed → `onThrow`.
4. Molotov / tear gas: dropped `Item` entity with infinite pickup delay, invulnerable, PDC-tagged with the item id; the tracker ticks it on core's scheduler until it lands, then applies the effect and removes the entity.

## core-api services used
`EventService` (interact listener), `TaskService` (trackers via `subscribe(KeyedTickable)`, fire cleanup via `delay`),
`CommandService.registerSubcommand("item", ...)`, `NamespaceService.getCustomItemKey()`.

## Data files
None. No `config.yml`; every value (ranges, durations, radii, effects) is a constant in the item/tracker classes.

## Threading
Everything runs on the main thread (Bukkit events and core's tick tasks). No async code.

## Lifecycle
- Enable: register items, listener, command. Core owns the listener and tasks.
- Disable: nothing to save. After #9: fire placed by Molotovs that hasn't been cleaned up yet is removed, and thrown entities are non-persistent so they aren't saved mid-flight.
- No reload command.
