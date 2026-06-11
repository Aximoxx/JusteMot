package fr.Aximoxx.justeMot;

import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {
    private Manager manager;
    private boolean playing;
    private static Main instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        getLogger().info("§7[§6JusteMot§7] §2Jvous avais manqué ????");

        manager = new Manager();
        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        getCommand("JusteMot").setExecutor(new Command());
        getCommand("JusteMot").setTabCompleter(new Command());
    }

    @Override
    public void onDisable() {
        getLogger().info("§7[§6JusteMot§7] §cÀ bientôt !");
    }

    public boolean isPlaying() { return playing; }
    public Manager getManager() { return manager; }
    public static Main getInstance() { return instance; }

    public void setPlaying(boolean playing) { this.playing = playing; }
}
