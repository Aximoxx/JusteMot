package fr.Aximoxx.justeMot;

import org.bukkit.Sound;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Command implements CommandExecutor, TabCompleter {
    private final List<String> completor = List.of("roll", "formatchat");

    @Override
    public boolean onCommand(@NonNull CommandSender sender, org.bukkit.command.@NonNull Command cmd, @NonNull String label, String @NonNull [] args) {

        if (args.length < 1) {
            sender.sendMessage("§f/lm §2roll §f|§c formatchat");
            return true;
        }

        switch (args[0]) {
            case "roll":
                if (Main.getInstance().isPlaying()) {
                    sender.sendMessage("§cUne partie est déjà en cours.");
                    if (sender instanceof Player p) p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 0.5f);
                    return true;
                }

                Main.getInstance().getManager().startNewGuess();
                break;

            case "formatchat":
                boolean format = Main.getInstance().getConfig().getBoolean("chat.formatchat");
                if (format) {
                    Main.getInstance().getConfig().set("chat.formatchat", false);
                } else Main.getInstance().getConfig().set("chat.formatchat", true);

                Main.getInstance().saveConfig();
                sender.sendMessage("§fNouveau status: " + (format ? "§c✘" : "§2✔"));
                if (sender instanceof Player p) p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
                break;

            default: sender.sendMessage("§f/lm §2roll §f|§c formatchat");
        }

        return false;
    }

    @Override
    public List<String> onTabComplete(@NonNull CommandSender sender, org.bukkit.command.@NonNull Command cmd, @NonNull String label, String @NonNull [] args) {
        if (args.length != 1) return List.of();

        List<String> completions = new ArrayList<>();
        String input = args[0].toLowerCase();

        for (String subCommand : completor) {
            if (subCommand.startsWith(input)) completions.add(subCommand);
        }

        return completions;
    }
}
