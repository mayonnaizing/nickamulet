package com.example.nickamulet;

import org.bukkit.plugin.java.JavaPlugin;

public final class NickAmuletPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        NickAmuletCommand command = new NickAmuletCommand();
        this.getCommand("nickamulet").setExecutor(command);
        getLogger().info("NickAmulet enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("NickAmulet disabled.");
    }
}
