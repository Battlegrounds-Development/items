package me.remag501.item.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Proxy;
import me.remag501.core.api.namespace.NamespaceService;
import me.remag501.item.item.GrenadeItem;
import me.remag501.item.manager.ItemManager;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;
import org.mockbukkit.mockbukkit.ServerMock;
import org.mockbukkit.mockbukkit.entity.PlayerMock;

class ItemsBGSCommandTest {

    private ServerMock server;
    private ItemManager itemManager;
    private ItemsBGSCommand command;

    @BeforeEach
    void setUp() {
        server = MockBukkit.mock();
        NamespacedKey key = new NamespacedKey("bgscore", "custom_item");
        // Only getCustomItemKey() is used by ItemManager.
        NamespaceService namespaces = (NamespaceService) Proxy.newProxyInstance(
                getClass().getClassLoader(), new Class<?>[] {NamespaceService.class},
                (proxy, method, args) -> key);
        itemManager = new ItemManager(namespaces);
        itemManager.registerItem(new GrenadeItem());
        command = new ItemsBGSCommand(itemManager);
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    private void run(org.bukkit.command.CommandSender sender, String... args) {
        command.onCommand(sender, server.getCommandMap().getCommand("help"), "itemsbgs", args);
    }

    @Test
    void helpShowsUsageInsteadOfUnknownSubcommand() {
        PlayerMock player = server.addPlayer();

        run(player, "help");

        assertEquals("§a--- ItemsBGS Command Help ---", player.nextMessage());
    }

    @Test
    void giveDropsWhatDoesNotFitInAFullInventory() {
        PlayerMock target = server.addPlayer();
        for (int slot = 0; slot < target.getInventory().getSize(); slot++) {
            target.getInventory().setItem(slot, new ItemStack(Material.DIRT, 64));
        }

        run(server.getConsoleSender(), "give", target.getName(), "grenade", "5");

        int dropped = target.getWorld().getEntitiesByClass(Item.class).stream()
                .filter(item -> "grenade".equals(itemManager.getCustomItemId(item.getItemStack())))
                .mapToInt(item -> item.getItemStack().getAmount())
                .sum();
        assertEquals(5, dropped);
    }

    @Test
    void consoleGiveDoesNotNameASender() {
        PlayerMock target = server.addPlayer();

        run(server.getConsoleSender(), "give", target.getName(), "grenade");

        assertEquals("§6§lITEMS §8» §7You received 1 grenade.", target.nextMessage());
    }

    @Test
    void playerGiveNamesTheSender() {
        PlayerMock admin = server.addPlayer("Admin");
        admin.setOp(true);
        PlayerMock target = server.addPlayer("Target");

        run(admin, "give", "Target", "grenade");

        String message = target.nextMessage();
        assertTrue(message.endsWith(" from Admin."), message);
    }
}
