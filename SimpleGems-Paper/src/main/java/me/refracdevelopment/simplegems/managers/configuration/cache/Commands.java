package me.refracdevelopment.simplegems.managers.configuration.cache;

import me.refracdevelopment.simplegems.SimpleGems;
import me.refracdevelopment.simplegems.managers.configuration.ConfigFile;
import me.refracdevelopment.simplegems.managers.configuration.Locale;

import java.util.List;

public class Commands {

    private enum CommandStrings {
        VERSION("version", "1", "Config version used for automated updating"),

        NAME("name", "gems"),
        ALIASES("aliases", List.of("consolegems", "simplegems")),

        WITHDRAW_NAME("subcommands.withdraw.name", "withdraw"),
        WITHDRAW_ALIASES("subcommands.withdraw.aliases", List.of()),

        SHOP_NAME("subcommands.shop.name", "shop"),
        SHOP_ALIASES("subcommands.shop.aliases", List.of()),

        TAKE_NAME("subcommands.take.name", "take"),
        TAKE_ALIASES("subcommands.take.aliases", List.of("remove")),

        GIVE_NAME("subcommands.give.name", "give"),
        GIVE_ALIASES("subcommands.give.aliases", List.of("add")),

        PAY_NAME("subcommands.pay.name", "pay"),
        PAY_ALIASES("subcommands.pay.aliases", List.of("send")),

        SET_NAME("subcommands.set.name", "set"),
        SET_ALIASES("subcommands.set.aliases", List.of()),

        TOP_NAME("subcommands.top.name", "top"),
        TOP_ALIASES("subcommands.top.aliases", List.of("leaderboard")),

        BALANCE_NAME("subcommands.balance.name", "balance"),
        BALANCE_ALIASES("subcommands.balance.aliases", List.of("bal")),

        RESET_NAME("subcommands.reset.name", "reset"),
        RESET_ALIASES("subcommands.reset.aliases", List.of("resetdata")),

        RANDOM_GIVE_NAME("subcommands.random-give.name", "randomgive"),
        RANDOM_GIVE_ALIASES("subcommands.random-give.aliases", List.of("rgive"));

        private final String key;
        private final Object value;
        private final List<String> comments;

        CommandStrings(String key, Object value, String... comments) {
            this.key = key;
            this.value = value;
            this.comments = List.of(comments);
        }

        String getKey() {
            return key;
        }

        Object getValue() {
            return value;
        }

        List<String> getComments() {
            return comments;
        }
    }

    private final SimpleGems plugin;

    public String GEMS_COMMAND_NAME;
    public List<String> GEMS_COMMAND_ALIASES;

    public String BALANCE_COMMAND_NAME;
    public List<String> BALANCE_COMMAND_ALIASES;

    public String SHOP_COMMAND_NAME;
    public List<String> SHOP_COMMAND_ALIASES;

    public String TOP_COMMAND_NAME;
    public List<String> TOP_COMMAND_ALIASES;

    public String PAY_COMMAND_NAME;
    public List<String> PAY_COMMAND_ALIASES;

    public String WITHDRAW_COMMAND_NAME;
    public List<String> WITHDRAW_COMMAND_ALIASES;

    public String UPDATE_COMMAND_NAME;
    public List<String> UPDATE_COMMAND_ALIASES;

    public String GIVE_COMMAND_NAME;
    public List<String> GIVE_COMMAND_ALIASES;

    public String TAKE_COMMAND_NAME;
    public List<String> TAKE_COMMAND_ALIASES;

    public String SET_COMMAND_NAME;
    public List<String> SET_COMMAND_ALIASES;

    public String RESET_COMMAND_NAME;
    public List<String> RESET_COMMAND_ALIASES;

    public String RANDOM_GIVE_COMMAND_NAME;
    public List<String> RANDOM_GIVE_COMMAND_ALIASES;

    public Commands() {
        this.plugin = SimpleGems.getInstance();

        String version = SimpleGems.getInstance().getCommandsFile().getString("version");

        /*if (version.isBlank() || !version.equals(CommandStrings.VERSION.getValue()))
            updateConfig();
        else
            loadConfig();*/

        loadConfig();
    }

    public void loadConfig() {
        GEMS_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("name");
        GEMS_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("aliases");

        BALANCE_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.balance.name");
        BALANCE_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.balance.aliases");

        SHOP_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.shop.name");
        SHOP_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.shop.aliases");

        TOP_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.top.name");
        TOP_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.top.aliases");

        PAY_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.pay.name");
        PAY_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.pay.aliases");

        WITHDRAW_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.withdraw.name");
        WITHDRAW_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.withdraw.aliases");

        UPDATE_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.update.name");
        UPDATE_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.update.aliases");

        GIVE_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.give.name");
        GIVE_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.give.aliases");

        TAKE_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.take.name");
        TAKE_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.take.aliases");

        SET_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.set.name");
        SET_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.set.aliases");

        RESET_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.reset.name");
        RESET_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.reset.aliases");

        RANDOM_GIVE_COMMAND_NAME = SimpleGems.getInstance().getCommandsFile().getString("subcommands.random-give.name");
        RANDOM_GIVE_COMMAND_ALIASES = SimpleGems.getInstance().getCommandsFile().getStringList("subcommands.random-give.aliases");
    }

    public void updateConfig() {
        ConfigFile config = plugin.getLocaleFile();
        boolean changed = false;

        for (CommandStrings key : CommandStrings.values()) {
            if (config.isSet(key.getKey()))
                continue;

            config.set(key.getKey(), key.getValue());
            if (!key.getComments().isEmpty())
                config.setComments(key.getKey(), key.getComments());

            changed = true;
        }

        if (changed) {
            config.save();
            config.reload();
            loadConfig();
        }
    }
}