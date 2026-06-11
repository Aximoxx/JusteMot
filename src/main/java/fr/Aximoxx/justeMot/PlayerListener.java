package fr.Aximoxx.justeMot;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class PlayerListener implements Listener {

    @EventHandler
    public void onMessage(AsyncPlayerChatEvent e) {
        Player p = e.getPlayer();

        if (Main.getInstance().getConfig().getBoolean("chat.formatchat")) e.setFormat("§f" + p.getName() + " §8| §7" + e.getMessage());

        if (!Main.getInstance().isPlaying()) return;
        e.setCancelled(true);

        if (e.getMessage().trim().equalsIgnoreCase(Main.getInstance().getManager().getWord())){
            for (Player player : Bukkit.getOnlinePlayers()) player.playSound(player.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_1, 1f, 1.2f);
            Bukkit.broadcastMessage("§2" + p.getName() + "§f à trouvé le mot !");
            Bukkit.broadcastMessage("§aIl s'agissait de: §6§l" + Main.getInstance().getManager().getWord());

            Main.getInstance().setPlaying(false);
            Main.getInstance().getManager().setWord(null);
        } else p.sendMessage("§b§l" + e.getMessage().toUpperCase() + " §fest un bon guess, §4mais c'est pas ça ! §chehe");
    }
}
