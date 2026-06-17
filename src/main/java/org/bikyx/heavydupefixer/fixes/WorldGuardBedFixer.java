package org.bikyx.heavydupefixer.fixes;

import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bikyx.heavydupefixer.HeavyDupeFixer;

public final class WorldGuardBedFixer implements Listener {

    private WorldGuardBedFixer() {}

    public static void register(HeavyDupeFixer plugin) {
        plugin.getServer().getPluginManager().registerEvents(new WorldGuardBedFixer(), plugin);
    }

    @EventHandler
    public void onBedClick(PlayerInteractEvent event) {
        Block block = event.getClickedBlock();
        ItemStack item = event.getItem();
        if (block != null && item != null && item.getType().name().contains("BED")) {
            LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(event.getPlayer());
            Location loc = new Location(new BukkitWorld(block.getWorld()), block.getX(), block.getY(), block.getZ());
            RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
            RegionQuery query = container.createQuery();
            if (!query.testBuild(loc, localPlayer, Flags.BUILD)) {
                event.setCancelled(true);
            }
        }
    }
}