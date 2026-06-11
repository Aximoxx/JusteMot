package fr.Aximoxx.justeMot;

import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class Command implements CommandExecutor, TabCompleter {
    private final List<String> completor = List.of("roll", "formatchat");

    @Override
    public boolean onCommand(@NonNull CommandSender sender, org.bukkit.command.@NonNull Command cmd, @NonNull String label, String @NonNull [] args) {

        if (args.length < 1) {
            sender.sendMessage("§f/lm §2roll§f/§cformatchat");
            return true;
        }

        switch (args[0]) {
            case "roll":
                Main.getInstance().getManager().startNewGuess();
                break;

            case "formatchat":
                boolean format = Main.getInstance().getConfig().getBoolean("chat.formatchat");
                if (format) {
                    Main.getInstance().getConfig().set("chat.formatchat", false);
                } else Main.getInstance().getConfig().set("chat.formatchat", true);

                Main.getInstance().saveConfig();
                sender.sendMessage("§fNouveau status: " + (format ? "§c✘" : "§2✔"));
                break;

                default: sender.sendMessage("§f/lm §2roll§f/§cformatchat");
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
