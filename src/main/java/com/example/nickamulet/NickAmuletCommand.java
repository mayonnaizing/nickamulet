package com.example.nickamulet;

import net.kyori.adventure.text.Component;
import org.bukkit.ChatColor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class NickAmuletCommand implements CommandExecutor {

    private static final String TEAM_NAME = "nickamulet_hide";
    private static final String FAKE_NAME = "AmuletAssassin";

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        // Only players can have their nametag/tab name changed.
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

        Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        Team team = board.getTeam(TEAM_NAME);
        if (team == null) {
            team = board.registerNewTeam(TEAM_NAME);
            team.setOption(Team.Option.NAME_TAG_VISIBILITY, Team.OptionStatus.NEVER);
        }

        if (team.hasEntry(player.getName())) {
            // Already hidden -> toggle back to normal.
            team.removeEntry(player.getName());
            player.playerListName(Component.text(player.getName()));
            player.sendMessage(ChatColor.GREEN + "Your nametag and tab list name are back to normal.");
        } else {
            // Hide the nametag above the player's head and rename them on the tab list.
            team.addEntry(player.getName());
            player.playerListName(Component.text(FAKE_NAME));
            player.sendMessage(ChatColor.GREEN + "Your nametag is now hidden and your tab name is "
                    + ChatColor.GOLD + FAKE_NAME + ChatColor.GREEN + ".");
        }

        return true;
    }
}
