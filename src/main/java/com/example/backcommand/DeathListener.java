package com.example.backcommand;

import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.Location;

public class DeathListener implements Listener {

    private final BackCommandPlugin plugin;

    public DeathListener(BackCommandPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Location deathLocation = event.getEntity().getLocation();
        plugin.getDeathLocations().put(event.getEntity().getUniqueId(), deathLocation);
    }
}
