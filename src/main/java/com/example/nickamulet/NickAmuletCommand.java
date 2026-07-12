package com.example.nickamulet;

import net.kyori.adventure.text.Component;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;

public class NickAmuletCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        // Only players can have their nametag/tab/chat name changed.
        if (!(sender instanceof Player player)) {
            sender.sendMessage(ChatColor.RED + "Only in-game players can use this command.");
            return true;
        }

        // Belt-and-suspenders op check, in addition to the permission
        // declared in plugin.yml (default: op).
        if (!player.isOp()) {
            player.sendMessage(ChatColor.RED + "You must be an operator to use this command.");
            return true;
        }

        Team team = NickAmuletUtil.getOrCreateTeam();

        if (team.hasEntry(player.getName())) {
            // Already hidden -> toggle back to normal.
            team.removeEntry(player.getName());
            player.playerListName(Component.text(player.getName()));
            player.sendMessage(ChatColor.GREEN + "Your nametag, tab name, and chat name are back to normal.");
        } else {
            // Hide the nametag, and rename the player on the tab list and in chat.
            team.addEntry(player.getName());
            player.playerListName(Component.text(NickAmuletUtil.FAKE_NAME));
            player.sendMessage(ChatColor.GREEN + "Your nametag is now hidden, and your tab and chat name are "
                    + ChatColor.GOLD + NickAmuletUtil.FAKE_NAME + ChatColor.GREEN + ".");
        }

        return true;
    }
}
