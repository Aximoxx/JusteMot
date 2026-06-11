package fr.Aximoxx.justeMot;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

public class Manager {
    private Words word = null;

    public void startNewGuess() {
        setWord(Words.random());

        for (Player player : Bukkit.getOnlinePlayers()) player.playSound(player.getLocation(), Sound.BLOCK_BEACON_ACTIVATE, 10f, 1f);
        Bukkit.broadcastMessage("§f-------------------------");
        Bukkit.broadcastMessage("§fUn nouveau mot à été choisi !");
        Bukkit.broadcastMessage("§7Synonyme: §a" + getSynonyme());
        Bukkit.broadcastMessage("§f-------------------------");

        Main.getInstance().setPlaying(true);

        Bukkit.getScheduler().runTaskLater(Main.getInstance(), () -> {
            if (Main.getInstance().isPlaying()) {
                Bukkit.broadcastMessage("§4§lLE TEMPS EST ÉCOULÉ !\n§fLe mot était §6§l" + getWord());
                for (Player player : Bukkit.getOnlinePlayers()) player.playSound(player.getLocation(), Sound.ITEM_GOAT_HORN_SOUND_6, 1f, 0.9f);
                Main.getInstance().setPlaying(false);
            }
        }, 1200L);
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
