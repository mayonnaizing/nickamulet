package com.example.nickamulet;

import org.bukkit.plugin.java.JavaPlugin;

public final class NickAmuletPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        NickAmuletCommand command = new NickAmuletCommand();
        this.getCommand("nickamulet").setExecutor(command);
        getServer().getPluginManager().registerEvents(new NickAmuletListener(), this);
        getLogger().info("NickAmulet enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("NickAmulet disabled.");
    }
}
