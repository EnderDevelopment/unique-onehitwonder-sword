package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

public final class SwordListener implements Listener {

    @EventHandler
    public void onHit(EntityDamageByEntityEvent event) {
        Entity damager = event.getDamager();
        if (!(damager instanceof Player attacker)) {
            return;
        }
        if (!(event.getEntity() instanceof Player)) {
            return;
        }

        ItemStack held = attacker.getInventory().getItemInMainHand();
        ItemMeta meta = held.getItemMeta();
        if (meta == null) {
            return;
        }
        Byte tag = meta.getPersistentDataContainer().get(BukkitHelper.swordKey(), org.bukkit.persistence.PersistentDataType.BYTE);
        if (tag == null || tag != (byte) 1) {
            return;
        }

        // One hit kill on players.
        event.setDamage(1000.0);

        // Consume the sword: break it by setting full durability, then remove leftovers.
        if (meta instanceof Damageable damageable) {
            damageable.setDamage(held.getType().getMaxDurability());
            held.setItemMeta(damageable);
        }

        // The durability change is applied on the item next tick; force removal then.
        org.bukkit.Bukkit.getScheduler().runTask(BukkitHelper.plugin(), () -> {
            ItemStack check = attacker.getInventory().getItemInMainHand();
            ItemMeta checkMeta = check.getItemMeta();
            if (checkMeta instanceof Damageable d && d.hasDamage()
                    && d.getDamage() >= check.getType().getMaxDurability()) {
                attacker.getInventory().setItemInMainHand(null);
                attacker.sendMessage(Component.text("Your Unselfish Sword crumbled to dust!").color(NamedTextColor.DARK_PURPLE));
            }
        });
    }
}
