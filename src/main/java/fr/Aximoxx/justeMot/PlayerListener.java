package fr.Aximoxx.justeMot;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.scheduler.BukkitRunnable;

public class PlayerListener implements Listener {

    @EventHandler
    public void onMessage(AsyncPlayerChatEvent e) {
        Player p = e.getPlayer();

        if (Main.getInstance().getConfig().getBoolean("chat.formatchat")) e.setFormat("§f" + p.getName() + " §8| §7" + e.getMessage());

        if (!Main.getInstance().isPlaying()) return;
        e.setCancelled(true);

        BossBar bar = Bukkit.createBossBar("§aGagnant: §f" + p.getName(), BarColor.YELLOW, BarStyle.SOLID);

        if (e.getMessage().trim().equalsIgnoreCase(Main.getInstance().getManager().getWord())){
            for (Player player : Bukkit.getOnlinePlayers()) {
                bar.addPlayer(player);

                new BukkitRunnable() {
                    int timer = 3;
                    @Override
                    public void run() {
                        if (timer-- == 0){
                            bar.removeAll();
                            cancel();
                        }
                    }
                }.runTaskTimer(Main.getInstance(), 0, 20L);

                player.playSound(player.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_1, 1f, 1.2f);
            }
            Bukkit.broadcastMessage("§2" + p.getName() + "§f à trouvé le mot !");
            Bukkit.broadcastMessage("§aIl s'agissait de: §6§l" + Main.getInstance().getManager().getWord());

            Main.getInstance().setPlaying(false);
            Main.getInstance().getManager().setWord(null);
        } else p.sendMessage("§b§l" + e.getMessage().toUpperCase() + " §fest un bon guess, §4mais c'est pas ça ! §chehe");
    }
}
