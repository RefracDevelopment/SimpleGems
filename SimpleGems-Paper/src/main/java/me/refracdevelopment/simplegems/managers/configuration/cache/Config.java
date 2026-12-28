package me.refracdevelopment.simplegems.managers.configuration.cache;

import me.refracdevelopment.simplegems.SimpleGems;

import java.util.List;

public class Config {
    
    private final SimpleGems plugin;
    
    // Settings
    public long STARTING_GEMS;
    public long LEADERBOARD_UPDATE_INTERVAL;
    public String DATA_TYPE;
    public boolean CHECK_FOR_UPDATES;
    public boolean BSTATS;
    public long AUTO_SAVING_INTERVAL;
    public boolean SHOULD_BROADCAST_AUTO_SAVING;

    // Top
    public String GEMS_TOP_TITLE;
    public String GEMS_TOP_FORMAT;
    public int GEMS_TOP_ENTRIES;
    public boolean BROADCAST_MESSAGE;

    // Messages
    public List<String> GEMS_BALANCE;

    // Gems Item
    public String GEMS_ITEM_MATERIAL;
    public int GEMS_ITEM_DURABILITY, GEMS_ITEM_CUSTOM_MODEL_DATA;
    public boolean GEMS_ITEM_CUSTOM_DATA, GEMS_ITEM_ITEMS_ADDER, GEMS_ITEM_GLOW;
    public String GEMS_ITEM_NAME;
    public List<String> GEMS_ITEM_LORE;

    public Config() {
        this.plugin = SimpleGems.getInstance();
        
        loadConfig();
    }

    public void loadConfig() {
        // Settings
        STARTING_GEMS = plugin.getConfigFile().getLong("starting-gems");
        LEADERBOARD_UPDATE_INTERVAL = plugin.getConfigFile().getLong("leaderboard-update-interval");
        DATA_TYPE = plugin.getConfigFile().getString("data-type");
        CHECK_FOR_UPDATES = plugin.getConfigFile().getBoolean("check-for-updates");
        BSTATS = plugin.getConfigFile().getBoolean("bstats");
        AUTO_SAVING_INTERVAL = plugin.getConfigFile().getLong("auto-saving-interval");
        SHOULD_BROADCAST_AUTO_SAVING = plugin.getConfigFile().getBoolean("broadcast-auto-saving");

        // Top
        GEMS_TOP_TITLE = plugin.getConfigFile().getString("gems-top.title");
        GEMS_TOP_FORMAT = plugin.getConfigFile().getString("gems-top.format");
        GEMS_TOP_ENTRIES = plugin.getConfigFile().getInt("gems-top.top-entries");
        BROADCAST_MESSAGE = plugin.getConfigFile().getBoolean("gems-top.broadcast-message");

        // Messages
        GEMS_BALANCE = plugin.getConfigFile().getStringList("gems-balance");

        // Gems Item
        GEMS_ITEM_MATERIAL = plugin.getConfigFile().getString("gems-item.material");
        GEMS_ITEM_DURABILITY = plugin.getConfigFile().getInt("gems-item.durability");
        GEMS_ITEM_CUSTOM_DATA = plugin.getConfigFile().getBoolean("gems-item.customData");
        GEMS_ITEM_CUSTOM_MODEL_DATA = plugin.getConfigFile().getInt("gems-item.customModelData");
        GEMS_ITEM_ITEMS_ADDER = plugin.getConfigFile().getBoolean("gems-item.itemsAdder");
        GEMS_ITEM_NAME = plugin.getConfigFile().getString("gems-item.name");
        GEMS_ITEM_GLOW = plugin.getConfigFile().getBoolean("gems-item.glow");
        GEMS_ITEM_LORE = plugin.getConfigFile().getStringList("gems-item.lore");
    }
}