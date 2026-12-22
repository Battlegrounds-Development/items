# Decisions

Settled by the owner (2026-12-19, `docs/OWNER_DECISIONS.md` in the workspace) or confirmed by PRs. Don't re-ask.

## Owner decisions that apply here
- **`/bgs item` enforces the same permission as `/itemsbgs`**: `itemsbgs.give`. BGSCore routes `/bgs item` straight to `ItemsBGSCommand`, so plugin.yml's command permission doesn't apply there and the executor must check it itself. Only ops, the console and plugins run these commands; regular players never do.
- **Every `/bgs` permission fix has a test that fails before the fix** (MockBukkit, non-op player refused).
- **Unused config is removed, not wired up.** (This plugin has no config file.)
- A reload must never halt gameplay (no reload command exists today; keep it that way if one is added: running fire and gas clouds finish normally).

## Confirmed behaviours (by PR)
- `itemsbgs.give` (default op) guards `/itemsbgs`; the legacy `molotovgrenades.give` is kept as a parent that grants it, so old permission grants keep working (plugin.yml).
- After #10: the permission is checked once at the top of the executor and the tab completer, for every subcommand (`help` included); non-ops get "You do not have permission to use this command." Tests: `ItemsBGSCommandTest.nonOpCannotGiveThemselvesItems`, `nonOpIsRefusedForEverySubcommand`.
- After #10: `/itemsbgs help` prints the usage; gives that don't fit a full inventory drop at the target's feet; console/command-block gives don't name a sender.
- After #9: Molotov fire still burning when the plugin disables is removed; thrown Molotov/tear-gas entities are not saved with the chunk; Molotovs also ignite on `CAVE_AIR`.
- Using an item needs no permission: anyone holding one can throw it.
