package org.bikyx.heavydupefixer;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import org.bikyx.heavydupefixer.fixes.RecipesFixer;
import org.bikyx.heavydupefixer.fixes.WorldGuardBedFixer;

public class HeavyDupeFixer extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        FileConfiguration config = getConfig();

        if (config.getBoolean("fixer.recipes", true)) {
            RecipesFixer.register(this);
            getLogger().info("Recipes fixer enabled.");
        }

        if (config.getBoolean("fixer.worldguard_bed", true)) {
            if (Bukkit.getPluginManager().getPlugin("WorldGuard") != null) {
                WorldGuardBedFixer.register(this);
                getLogger().info("WorldGuard bed fixer enabled.");
            } else {
                getLogger().warning("WorldGuard not found, bed fixer disabled.");
            }
        }

        Bukkit.getConsoleSender().sendMessage(ChatColor.BLUE + "\n" +
                "██╗░░██╗███████╗░█████╗░██╗░░░██╗██╗░░░██╗\n" +
                "██║░░██║██╔════╝██╔══██╗██║░░░██║╚██╗░██╔╝\n" +
                "███████║█████╗░░███████║██║░░░██║░╚████╔╝\n" +
                "██╔══██║██╔══╝░░██╔══██║╚██╗░██╔╝░░╚██╔╝\n" +
                "██║░░██║███████╗██║░░██║░╚████╔╝░░░░██║\n" +
                "╚═╝░░╚═╝╚══════╝╚═╝░░╚═╝░░╚═══╝░░░░░╚═╝\n" +
                "\n" +
                "██████╗░██╗░░░██╗██████╗░███████╗███████╗██╗██╗░░██╗███████╗██████╗░\n" +
                "██╔══██╗██║░░░██║██╔══██╗██╔════╝██╔════╝██║╚██╗██╔╝██╔════╝██╔══██╗\n" +
                "██║░░██║██║░░░██║██████╔╝█████╗░░█████╗░░██║░╚███╔╝░█████╗░░██████╔╝\n" +
                "██║░░██║██║░░░██║██╔═══╝░██╔══╝░░██╔══╝░░██║░██╔██╗░██╔══╝░░██╔══██╗\n" +
                "██████╔╝╚██████╔╝██║░░░░░███████╗██║░░░░░██║██╔╝╚██╗███████╗██║░░██║\n" +
                "╚═════╝░░╚═════╝░╚═╝░░░░░╚══════╝╚═╝░░░░░╚═╝╚═╝░░╚═╝╚══════╝╚═╝░░╚═╝");
    }

    @Override
    public void onDisable() {
        Bukkit.getConsoleSender().sendMessage(ChatColor.BLUE + "\n" +
                "██╗░░██╗███████╗░█████╗░██╗░░░██╗██╗░░░██╗\n" +
                "██║░░██║██╔════╝██╔══██╗██║░░░██║╚██╗░██╔╝\n" +
                "███████║█████╗░░███████║██║░░░██║░╚████╔╝\n" +
                "██╔══██║██╔══╝░░██╔══██║╚██╗░██╔╝░░╚██╔╝\n" +
                "██║░░██║███████╗██║░░██║░╚████╔╝░░░░██║\n" +
                "╚═╝░░╚═╝╚══════╝╚═╝░░╚═╝░░╚═══╝░░░░░╚═╝\n" +
                "\n" +
                "██████╗░██╗░░░██╗██████╗░███████╗███████╗██╗██╗░░██╗███████╗██████╗░\n" +
                "██╔══██╗██║░░░██║██╔══██╗██╔════╝██╔════╝██║╚██╗██╔╝██╔════╝██╔══██╗\n" +
                "██║░░██║██║░░░██║██████╔╝█████╗░░█████╗░░██║░╚███╔╝░█████╗░░██████╔╝\n" +
                "██║░░██║██║░░░██║██╔═══╝░██╔══╝░░██╔══╝░░██║░██╔██╗░██╔══╝░░██╔══██╗\n" +
                "██████╔╝╚██████╔╝██║░░░░░███████╗██║░░░░░██║██╔╝╚██╗███████╗██║░░██║\n" +
                "╚═════╝░░╚═════╝░╚═╝░░░░░╚══════╝╚═╝░░░░░╚═╝╚═╝░░╚═╝╚══════╝╚═╝░░╚═╝");
    }
}