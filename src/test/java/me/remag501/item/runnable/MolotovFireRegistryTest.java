package me.remag501.item.runnable;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;

class MolotovFireRegistryTest {

    private World world;
    private final MolotovFireRegistry registry = new MolotovFireRegistry();

    @BeforeEach
    void setUp() {
        world = MockBukkit.mock().addSimpleWorld("world");
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    private Block fireAt(int x, int y, int z) {
        Block block = world.getBlockAt(x, y, z);
        block.setType(Material.FIRE);
        registry.track(block);
        return block;
    }

    @Test
    void extinguishRemovesTrackedFire() {
        Block block = fireAt(0, 64, 0);

        registry.extinguish(block);

        assertEquals(Material.AIR, block.getType());
        assertEquals(0, registry.size());
    }

    @Test
    void extinguishLeavesBlocksThatAreNoLongerFire() {
        Block block = fireAt(0, 64, 0);
        block.setType(Material.STONE); // a player built over the fire

        registry.extinguish(block);

        assertEquals(Material.STONE, block.getType());
    }

    @Test
    void extinguishIgnoresFireThisPluginDidNotPlace() {
        Block block = world.getBlockAt(5, 64, 5);
        block.setType(Material.FIRE);

        registry.extinguish(block);

        assertEquals(Material.FIRE, block.getType());
    }

    @Test
    void extinguishAllClearsEveryPendingFire() {
        Block a = fireAt(0, 64, 0);
        Block b = fireAt(1, 64, 0);
        Block handled = fireAt(2, 64, 0);
        registry.extinguish(handled);

        registry.extinguishAll();

        assertEquals(Material.AIR, a.getType());
        assertEquals(Material.AIR, b.getType());
        assertEquals(0, registry.size());
    }
}
