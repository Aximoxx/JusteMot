package fr.Aximoxx.justeMot;

import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NonNull;

public class Command implements CommandExecutor {

    @Override
    public boolean onCommand(@NonNull CommandSender sender, org.bukkit.command.@NonNull Command cmd, @NonNull String label, String @NonNull [] args) {

        if (args.length < 1) {
            sender.sendMessage("§f/lm §aroll §8|§e formatchat");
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

                default: sender.sendMessage("§f/lm §aroll §8|§e formatchat");
        }

        return false;
    }
}
