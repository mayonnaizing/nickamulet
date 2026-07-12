package com.example.nickamulet;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class NickAmuletListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        if (NickAmuletUtil.isNicked(player)) {
            // Tab list name doesn't persist across a relog on its own, so reapply it.
            player.playerListName(Component.text(NickAmuletUtil.FAKE_NAME));
            event.joinMessage(Component.text(NickAmuletUtil.FAKE_NAME + " joined the game.")
                    .color(NamedTextColor.YELLOW));
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (NickAmuletUtil.isNicked(player)) {
            event.quitMessage(Component.text(NickAmuletUtil.FAKE_NAME + " left the game.")
                    .color(NamedTextColor.YELLOW));
        }
    }

    @EventHandler
    public void onChat(AsyncChatEvent event) {
        Player player = event.getPlayer();
        if (NickAmuletUtil.isNicked(player)) {
            event.renderer((source, sourceDisplayName, message, viewer) ->
                    Component.text()
                            .append(Component.text("<" + NickAmuletUtil.FAKE_NAME + "> "))
                            .append(message)
                            .build());
        }
    }
}
