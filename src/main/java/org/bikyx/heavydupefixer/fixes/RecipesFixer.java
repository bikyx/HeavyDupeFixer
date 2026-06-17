package org.bikyx.heavydupefixer.fixes;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketEvent;
import org.bukkit.entity.Player;
import org.bikyx.heavydupefixer.HeavyDupeFixer;

import java.util.Objects;
import java.util.Set;

public final class RecipesFixer {

    private RecipesFixer() {
    }

    public static void register(HeavyDupeFixer plugin) {
        ProtocolManager protocolManager = ProtocolLibrary.getProtocolManager();

        protocolManager.addPacketListener(new PacketAdapter(plugin, PacketType.Play.Server.AUTO_RECIPE) {
            @Override
            public void onPacketSending(PacketEvent event) {
                event.setCancelled(true);
            }
        });
        protocolManager.addPacketListener(new PacketAdapter(plugin, PacketType.Play.Server.RECIPES) {
            @Override
            public void onPacketSending(PacketEvent event) {
                event.setCancelled(true);
            }
        });

        protocolManager.addPacketListener(new PacketAdapter(plugin, PacketType.Play.Server.RECIPE_UPDATE) {
            @Override
            public void onPacketSending(PacketEvent event) {
                event.setCancelled(true);
            }
        });

        plugin.getServer().getOnlinePlayers().forEach(RecipesFixer::undiscoverAllRecipes);
    }

    private static void undiscoverAllRecipes(Player player) {
        Set<org.bukkit.NamespacedKey> discovered = player.getDiscoveredRecipes();
        Objects.requireNonNull(discovered).forEach(player::undiscoverRecipe);
    }
}