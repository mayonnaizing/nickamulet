package com.example.nickamulet;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public final class NickAmuletUtil {

    public static final String TEAM_NAME = "nickamulet_hide";
    public static final String FAKE_NAME = "AmuletAssassin";

    private NickAmuletUtil() {
    }

    /**
     * Gets the scoreboard team used to hide nametags, creating it if it
     * doesn't exist yet.
     */
    public static Team getOrCreateTeam() {
        Scoreboard board = Bukkit.getScoreboardManager().getMainScoreboard();
        Team team = board.getTeam(TEAM_NAME);
        if (team == null) {
            team = board.registerNewTeam(TEAM_NAME);
            team.setOption(Team.Option.NAME_TAG_VISIBILITY, Team.OptionStatus.NEVER);
        }
        return team;
    }

    /**
     * Whether the given player currently has their nametag hidden / is
     * using the AmuletAssassin identity.
     */
    public static boolean isNicked(Player player) {
        return getOrCreateTeam().hasEntry(player.getName());
    }
}
