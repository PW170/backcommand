package com.example.backcommand;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Location;

public final class BackCommandPlugin extends JavaPlugin {

    private final Map<UUID, Location> deathLocations = new HashMap<>();

    @Override
    public void onEnable() {
        // Register the death listener
        getServer().getPluginManager().registerEvents(new DeathListener(this), this);
        // Register the /back command
        getCommand("back").setExecutor(new BackCommandExecutor(this));
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public Map<UUID, Location> getDeathLocations() {
        return deathLocations;
    }
}

