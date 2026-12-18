package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public final class Main extends JavaPlugin {

    private NamespacedKey swordKey;

    @Override
    public void onEnable() {
        swordKey = new NamespacedKey(this, "unselfish_sword");
        BukkitHelper.init(this, swordKey);
        getServer().getPluginManager().registerEvents(new SwordListener(), this);
        getLogger().info("UnselfishSword enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("UnselfishSword disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Player target;
        if (args.length >= 1) {
            target = getServer().getPlayer(args[0]);
            if (target == null) {
                sender.sendMessage(Component.text("Player not found: " + args[0]).color(NamedTextColor.RED));
                return true;
            }
        } else if (sender instanceof Player player) {
            target = player;
        } else {
            sender.sendMessage(Component.text("Usage: /unselfishsword <player>").color(NamedTextColor.RED));
            return true;
        }

        target.getInventory().addItem(createSword());
        target.sendMessage(Component.text("You received an Unselfish Sword: one hit kills a player, but the sword is destroyed after one use!").color(NamedTextColor.GOLD));
        if (!target.equals(sender)) {
            sender.sendMessage(Component.text("Gave an Unselfish Sword to " + target.getName() + ".").color(NamedTextColor.GREEN));
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return getServer().getOnlinePlayers().stream()
                    .map(Player::getName)
                    .filter(name -> name.toLowerCase().startsWith(args[0].toLowerCase()))
                    .toList();
        }
        return List.of();
    }

    private ItemStack createSword() {
        ItemStack sword = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta meta = sword.getItemMeta();
        if (meta != null) {
            meta.displayName(Component.text("Unselfish Sword").color(NamedTextColor.LIGHT_PURPLE));
            meta.lore(List.of(
                    Component.text("One hit kills a player.").color(NamedTextColor.GRAY),
                    Component.text("Destroys itself after one use.").color(NamedTextColor.GRAY)
            ));
            meta.setUnbreakable(true);
            meta.getPersistentDataContainer().set(swordKey, PersistentDataType.BYTE, (byte) 1);
            sword.setItemMeta(meta);
        }
        return sword;
    }
}
