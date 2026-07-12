package com.example.nickamulet;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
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
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();

        // Only rewrite the message if the killer is currently nicked.
        if (killer != null && NickAmuletUtil.isNicked(killer)) {
            Component deathMessage = event.deathMessage();
            if (deathMessage != null) {
                // Vanilla/Paper build the message as a Component (handles all the
                // different death causes: slain, shot, blown up, etc). Rather than
                // reimplementing every death-cause phrase, take the generated
                // message and swap the killer's real name for the fake one.
                String plain = PlainTextComponentSerializer.plainText().serialize(deathMessage);
                String replaced = plain.replace(killer.getName(), NickAmuletUtil.FAKE_NAME);
                event.deathMessage(Component.text(replaced));
            }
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
