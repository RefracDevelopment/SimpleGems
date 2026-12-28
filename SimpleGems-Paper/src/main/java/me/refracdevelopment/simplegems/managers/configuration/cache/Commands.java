package me.refracdevelopment.simplegems.managers.configuration.cache;

import me.refracdevelopment.simplegems.SimpleGems;
import me.refracdevelopment.simplegems.managers.configuration.ConfigFile;
import me.refracdevelopment.simplegems.managers.configuration.Locale;

import java.util.List;

public class Commands {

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

        loadConfig();
    }

    public void loadConfig() {
        GEMS_COMMAND_NAME = plugin.getCommandsFile().getString("name");
        GEMS_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("aliases");

        BALANCE_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.balance.name");
        BALANCE_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.balance.aliases");

        SHOP_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.shop.name");
        SHOP_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.shop.aliases");

        TOP_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.top.name");
        TOP_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.top.aliases");

        PAY_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.pay.name");
        PAY_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.pay.aliases");

        WITHDRAW_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.withdraw.name");
        WITHDRAW_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.withdraw.aliases");

        UPDATE_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.update.name");
        UPDATE_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.update.aliases");

        GIVE_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.give.name");
        GIVE_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.give.aliases");

        TAKE_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.take.name");
        TAKE_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.take.aliases");

        SET_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.set.name");
        SET_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.set.aliases");

        RESET_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.reset.name");
        RESET_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.reset.aliases");

        RANDOM_GIVE_COMMAND_NAME = plugin.getCommandsFile().getString("subcommands.random-give.name");
        RANDOM_GIVE_COMMAND_ALIASES = plugin.getCommandsFile().getStringList("subcommands.random-give.aliases");
    }
}