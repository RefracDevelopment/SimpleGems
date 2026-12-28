package me.refracdevelopment.simplegems.commands;

import de.tr7zw.nbtapi.NBT;
import me.refracdevelopment.simplegems.SimpleGems;
import me.refracdevelopment.simplegems.player.Profile;
import me.refracdevelopment.simplegems.utilities.Methods;
import me.refracdevelopment.simplegems.utilities.chat.Placeholders;
import me.refracdevelopment.simplegems.utilities.chat.RyMessageUtils;
import me.refracdevelopment.simplegems.utilities.chat.StringPlaceholders;
import me.refracdevelopment.simplegems.utilities.command.SubCommand;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class ReclaimCommand  extends SubCommand {

    @Override
    public String getName() {
        return "reclaim";
    }

    @Override
    public List<String> getAliases() {
        return List.of();
    }

    @Override
    public String getDescription() {
        return SimpleGems.getInstance().getLocaleFile().getString("command-reclaim-description");
    }

    @Override
    public String getSyntax() {
        return "";
    }

    @Override
    public void perform(CommandSender commandSender, String[] args) {
        if (!(commandSender instanceof Player player))
            return;
        
        Profile profile = SimpleGems.getInstance().getProfileManager().getProfile(player.getUniqueId());

        if (profile == null || profile.getData() == null)
            return;

        boolean foundGems = false;
        long totalGems = 0;

        for (ItemStack item : player.getInventory().getContents()) {
            ItemStack gemsItem;

            if (item == null || item.getItemMeta() == null)
                continue;

            long foundValue = NBT.get(item, nbt -> (Double) nbt.getDouble("gems-item-value")).longValue();

            if (foundValue > 0) {
                gemsItem = Methods.getGemsItem(player, foundValue, true);

                if (gemsItem == null || gemsItem.getItemMeta() == null)
                    continue;

                if (!item.isSimilar(gemsItem))
                    continue;

                player.getInventory().removeItem(gemsItem);

                profile.getData().getGems().incrementAmount(foundValue);

                totalGems += foundValue;

                if (!foundGems)
                    foundGems = true;
            }
        }

        if (foundGems) {
            StringPlaceholders placeholders = StringPlaceholders.builder()
                    .addAll(Placeholders.setPlaceholders(player))
                    .add("value", String.valueOf(totalGems))
                    .add("gems", String.valueOf(totalGems))
                    .add("gems_formatted", Methods.format(totalGems))
                    .add("gems_decimal", Methods.formatDecimal(totalGems))
                    .build();

            RyMessageUtils.sendPluginMessage(player, "gems-reclaimed", placeholders);
        } else {
            RyMessageUtils.sendPluginMessage(player, "reclaim-failed");
        }
    }

    @Override
    public List<String> getSubcommandArguments(Player player, String[] args) {
        return null;
    }
}
