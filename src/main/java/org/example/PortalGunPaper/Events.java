package org.example.PortalGunPaper;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class Events implements Listener {

    @EventHandler
    public void onSmackSkye(EntityDamageByEntityEvent e) {
        if (!(e.getDamager() instanceof Player)) {
            return;
        }

        if (!(e.getEntity() instanceof Player)) {
            return;
        }

        Player player = (Player) e.getEntity();
        Player smacker = (Player) e.getDamager();

        if (player.displayName().equals(Component.text("SkyeTheTimeBeast"))) {
            player.sendMessage("You got smacked skye!!");
            smacker.sendMessage("You smacked a skye!");
        }

    }

}
