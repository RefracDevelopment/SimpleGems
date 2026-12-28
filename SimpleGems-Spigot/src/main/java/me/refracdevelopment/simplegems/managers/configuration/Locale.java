package me.refracdevelopment.simplegems.managers.configuration;

import me.refracdevelopment.simplegems.SimpleGems;

import java.io.File;
import java.util.List;

public class Locale {

    private final SimpleGems plugin;

    public Locale() {
        this.plugin = SimpleGems.getInstance();

        load();
    }

    public void load() {
        String localeType = plugin.getConfigFile().getString("locale", "en_US");

        File file = new File(plugin.getDataFolder(), "locale/" + localeType + ".yml");

        if (!file.exists()) {
            plugin.saveResource("locale/" + localeType + ".yml", false);
        }

        plugin.setLocaleFile(new ConfigFile(plugin, "locale/" + localeType + ".yml"));
    }
}
