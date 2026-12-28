package me.refracdevelopment.simplegems.managers.configuration;

import me.refracdevelopment.simplegems.SimpleGems;

import java.io.File;
import java.util.List;

public class Locale {

    private enum Strings {
        // Version
        VERSION("version", "1", "Config version used for automated updating"),

        // Plugin Message Prefix
        PREFIX("prefix", "<gradient:#8A2387:#E94057:#F27121:0>SimpleGems &8| &r", "Plugin Message Prefix"),

        // Generic Messages
        NO_PERMISSION("no-permission", "&cYou don't have permission for that!", "Generic Messages"),
        NO_CONSOLE("no-console", "&cOnly players may execute this command."),
        UNKNOWN_COMMAND("unknown-command", "Unknown command, use &d/%cmd%&f help for more info"),
        INVALID_PLAYER("invalid-player", "&cYou provided an invalid player."),
        LEADERBOARD_UPDATE("leaderboard-update", "&eThe leaderboard has been updated."),
        INVALID_GEMS("invalid-gems", "&cThat player doesn't have enough gems to take."),
        INVALID_NUMBER("invalid-number", "&cYou provided an invalid or negative number."),
        INVALID_CATEGORY("invalid-category", "&cYou provided a shop category that doesn't exist."),
        PURCHASE_CANCELLED("purchase-cancelled", "&cYou're purchase has been cancelled."),
        PURCHASE_CONFIRMED("purchase-confirmed", "&aYou're purchase has been confirmed."),
        AUTO_SAVING("auto-saving", "&eAll player data has been saved."),

        // Kick Messages
        KICK_MESSAGES_ERROR("kick-messages-error", "&cERROR: Profile returned null.", "Kick Messages"),

        // Base Command Message
        BASE_COMMAND_COLOR("base-command-color", "&e", "Base Command Message"),
        BASE_COMMAND_HELP("base-command-help", "&eUse &b/%cmd% help &efor command information."),

        // Gems Command Messages
        CANT_PAY_YOURSELF("cant-pay-yourself", "&cYou can't pay yourself.", "Gems Command Messages"),
        NOT_ENOUGH_GEMS("not-enough-gems", "&cYou don't have enough gems to buy %item%&c."),
        NOT_ENOUGH_PAY("not-enough-pay", "&cYou don't have enough gems to pay %target%."),
        NOT_ENOUGH_WITHDRAW("not-enough-withdraw", "&cYou don't have enough gems to withdraw."),
        SHOP_DISABLED("shop-disabled", "&cThe shop is currently disabled."),
        GEMS_BALANCE("gems-balance", "&d%target% &ehas &c%gems_formatted% &egems."),
        GEMS_PAID("gems-paid", "&eYou paid &d%target% &c%gems_formatted% &egems."),
        GEMS_WITHDRAWN("gems-withdrawn", "&eYou've withdrawn &cx%gems_formatted% &egems."),
        GEMS_DEPOSITED("gems-deposited", "&eYou've deposited &c%gems_formatted% &egems."),
        GEMS_RECEIVED("gems-received", "&d%player% &ejust paid you &c%gems_formatted% &egems."),
        GEMS_GIVEN("gems-given", "&eYou've given &c%gems_formatted% &egems to &d%target%&e."),
        GEMS_GAINED("gems-gained", "&eYou've received &c%gems_formatted% &egems."),
        GEMS_TAKEN("gems-taken", "&eYou've taken &c%gems_formatted% &egems from &d%target%&e."),
        GEMS_LOST("gems-lost", "&eYou've lost &c%gems_formatted% &egems."),
        GEMS_SET("gems-set", "&eYou've set &d%target%'s &egems to &c%gems_formatted%&e."),
        GEMS_SETTED("gems-setted", "&eYour gems have been set to &c%gems_formatted%&e."),
        STARTING_GEMS_RECEIVED("starting-gems-received", "&eYou've received &c%gems_formatted% &egems for being a new player!"),
        NO_LEADERBOARD_DATA("no-leaderboard-data", "&cNo leaderboard data could be found."),
        GEMS_RECLAIMED("gems-reclaimed", "&eYou''ve reclaimed &c%gems_formatted% &egems into your account!"),
        RECLAIM_FAILED("reclaim-failed", "&cThe reclaim failed due to no valid legacy gems found."),

        // Commands
        COMMAND_HELP_TITLE("command-help-title", "&fAvailable Commands:", "Help Command"),
        COMMAND_HELP_DESCRIPTION("command-help-description", "Displays the help menu."),
        COMMAND_HELP_LIST_DESCRIPTION("command-help-list-description", "&8 - &d/%cmd% %subcmd% %args% &7- %desc%"),
        COMMAND_HELP_LIST_DESCRIPTION_NO_ARGS("command-help-list-description-no-args", "&8 - &d/%cmd% %subcmd% &7- %desc%"),
        COMMAND_SHOP_DESCRIPTION("command-shop-description", "Opens the gems shop.", "Shop Command"),
        COMMAND_DEPOSIT_DESCRIPTION("command-deposit-description", "Allows you to deposit all gems in your inventory.", "Deposit Command"),
        COMMAND_BALANCE_DESCRIPTION("command-balance-description", "Display either your or other players gems balance.", "Balance Command"),
        COMMAND_WITHDRAW_DESCRIPTION("command-withdraw-description", "Allows you to withdraw gems in item form.", "Withdraw Command"),
        COMMAND_PAY_DESCRIPTION("command-pay-description", "Allows you to pay someones' gems.", "Pay Command"),
        COMMAND_GIVE_DESCRIPTION("command-give-description", "Allows you to give someones' gems.", "Give Command"),
        COMMAND_TAKE_DESCRIPTION("command-take-description", "Allows you to take away others' gems.", "Take Command"),
        COMMAND_SET_DESCRIPTION("command-set-description", "Allows you to set someones' gems.", "Set Command"),
        COMMAND_RELOAD_DESCRIPTION("command-reload-description", "Reloads the plugin", "Reload Command"),
        COMMAND_RELOAD_SUCCESS("command-reload-success", "&aConfiguration and locale files were reloaded."),
        COMMAND_VERSION_DESCRIPTION("command-version-description", "Display the version info for SimpleGems", "Version Command"),
        COMMAND_TOP_DESCRIPTION("command-top-description", "Display the top leaderboard info for SimpleGems", "Top Command"),
        COMMAND_RESET_DESCRIPTION("command-reset-description", "Allows you to reset a player's data or the entire database", "Reset Command"),
        COMMAND_RANDOM_GIVE_DESCRIPTION("command-random-give-description", "Allows you to give someone a random amount of gems.", "Random Give Command"),
        COMMAND_RECLAIM_DESCRIPTION("command-reclaim-description", "Allows you to reclaim invalid withdrawn gems due to update breaking changes.", "Reclaim Command");

        private final String key;
        private final Object value;
        private final List<String> comments;

        Strings(String key, Object value, String... comments) {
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

        String version = plugin.getLocaleFile().getString("version", "");

        if (version.isBlank() || !version.equals(Strings.VERSION.getValue()))
            updateConfig();
    }

    public void updateConfig() {
        ConfigFile config = plugin.getLocaleFile();
        boolean changed = false;

        for (Strings key : Strings.values()) {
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
        }
    }
}
