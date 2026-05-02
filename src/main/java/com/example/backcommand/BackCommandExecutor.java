package com.example.backcommand;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.Location;

public class BackCommandExecutor implements CommandExecutor {

    private final BackCommandPlugin plugin;

    public BackCommandExecutor(BackCommandPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "This command can only be used by players.");
            return true;
        }

        Player player = (Player) sender;

        if (!player.hasPermission("back.use")) {
            player.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
            return true;
        }

        Location deathLocation = plugin.getDeathLocations().get(player.getUniqueId());

        if (deathLocation == null) {
            player.sendMessage(ChatColor.RED + "You have no death location to return to.");
            return true;
        }

        player.teleport(deathLocation);
        player.sendMessage(ChatColor.GREEN + "Teleported you back to your death location.");
        plugin.getDeathLocations().remove(player.getUniqueId());

        return true;
    }
}
