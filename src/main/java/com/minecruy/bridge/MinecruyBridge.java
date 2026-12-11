package com.minecruy.bridge;

import org.bukkit.plugin.java.JavaPlugin;

public class MinecruyBridge extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("MINECRUY Bridge iniciado.");

        if (getServer().getPluginManager().getPlugin("LuckPerms") == null) {
            getLogger().severe("LuckPerms no está instalado. Desactivando MINECRUY Bridge.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        getLogger().info("LuckPerms detectado correctamente.");
    }

    @Override
    public void onDisable() {
        getLogger().info("MINECRUY Bridge desactivado.");
    }
}
