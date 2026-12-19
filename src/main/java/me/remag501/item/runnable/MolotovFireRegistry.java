package me.remag501.item.runnable;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Remembers the fire blocks Molotovs have placed until their timed cleanup removes them,
 * so the plugin can still clear them if it is disabled (or the server stops) first.
 * Without this, fire placed shortly before a shutdown is never removed.
 */
public class MolotovFireRegistry {

    private final Set<Location> placedFire = new LinkedHashSet<>();

    /** Records a fire block this plugin placed. */
    public void track(Block block) {
        placedFire.add(block.getLocation());
    }

    /** Removes the fire at {@code block} if it is still there and forgets the block. */
    public void extinguish(Block block) {
        if (placedFire.remove(block.getLocation())) {
            clearFire(block);
        }
    }

    /** Removes every fire block still tracked. Call from onDisable. */
    public void extinguishAll() {
        for (Location location : placedFire) {
            if (location.isWorldLoaded()) {
                clearFire(location.getBlock());
            }
        }
        placedFire.clear();
    }

    /** Number of fire blocks still waiting for cleanup. */
    public int size() {
        return placedFire.size();
    }

    private static void clearFire(Block block) {
        if (block.getType() == Material.FIRE) {
            block.setType(Material.AIR);
        }
    }
}
