
package com.minecruy.bridge;

import org.bukkit.plugin.java.JavaPlugin;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class MinecruyBridge extends JavaPlugin {

    private HttpClient client;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        getLogger().info("MINECRUY Bridge iniciado.");
        getLogger().info("LuckPerms detectado: "
                + (getServer().getPluginManager()
                .getPlugin("LuckPerms") != null));

        getLogger().info("API configurada: "
                + getConfig().getString("api.url"));
    }

    @Override
    public void onDisable() {
        getLogger().info("MINECRUY Bridge desactivado.");
    }
}
