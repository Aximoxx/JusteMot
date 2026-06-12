package fr.Aximoxx.justeMot;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class Manager {
    private Words word = null;

    public void startNewGuess() {
        setWord(Words.random());
        BossBar bar = Bukkit.createBossBar("§fTemps restant: ", BarColor.RED, BarStyle.SEGMENTED_6);

        for (Player player : Bukkit.getOnlinePlayers()) {

            player.sendTitle("§fUn nouveau mot à été choisi !", "§7Synonyme: §a" + getSynonyme(), 10, 40, 10);

            bar.addPlayer(player);
            player.playSound(player.getLocation(), Sound.BLOCK_BEACON_ACTIVATE, 10f, 1f);
        }

        Bukkit.broadcastMessage("§f-------------------------");
        Bukkit.broadcastMessage("§fUn nouveau mot à été choisi !");
        Bukkit.broadcastMessage("§7Synonyme: §a" + getSynonyme());
        Bukkit.broadcastMessage("§f-------------------------");

        Main.getInstance().setPlaying(true);

        new BukkitRunnable() {
            int timer = 60;
            @Override
            public void run() {
                if (!Main.getInstance().isPlaying()) bar.removeAll();

                if (timer == 0) {
                    if (Main.getInstance().isPlaying()) {
                        Bukkit.broadcastMessage("§4§lLE TEMPS EST ÉCOULÉ !\n§fLe mot était §6§l" + getWord());
                        for (Player player : Bukkit.getOnlinePlayers())
                            player.playSound(player.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_6, 1f, 0.9f);
                        Main.getInstance().setPlaying(false);
                        bar.removeAll();
                    }
                }

                if (timer == 0){
                    cancel();
                    return;
                }

                bar.setProgress(timer / 60.0);
                bar.setTitle("§fTemps restant: §6" + timer);
                timer--;
            }
        }.runTaskTimer(Main.getInstance(), 0, 20L);
    }

    private String getSynonyme() {
        return word == null ? "Aucun mot n'a été généré" : word.getSynonym();
    }

    public String getWord() {
        return word == null ? null : word.getWord();
    }

    public void setWord(Words word) {
        this.word = word;
    }
}
