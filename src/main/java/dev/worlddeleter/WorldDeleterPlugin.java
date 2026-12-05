package dev.worlddeleter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;

public final class WorldDeleterPlugin extends JavaPlugin implements Listener {
    private final AtomicBoolean commandsQueued = new AtomicBoolean(false);

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();
        Bukkit.getPluginManager().registerEvents(this, this);
    }

    @EventHandler
    public void onServerLoad(ServerLoadEvent event) {
        if (!commandsQueued.compareAndSet(false, true)) {
            return;
        }

        long delayTicks = getDelayTicks();
        getLogger().info("Server has loaded. Running startup commands in " + (delayTicks / 20L) + " seconds.");
        Bukkit.getGlobalRegionScheduler().runDelayed(this, task -> runStartupCommands(), delayTicks);
    }

    private long getDelayTicks() {
        long delayTicks = Math.max(0L, getConfig().getLong("delay-seconds", 60L) * 20L);
        long minimumDelayTicks = Math.max(0L, getConfig().getLong("minimum-delay-ticks", 300L));
        return Math.max(delayTicks, minimumDelayTicks);
    }

    private void runStartupCommands() {
        List<String> commands = new ArrayList<>(getConfig().getStringList("commands"));
        if (commands.isEmpty()) {
            getLogger().warning("No commands configured. Nothing to run.");
            return;
        }

        ConsoleCommandSender console = Bukkit.getConsoleSender();
        for (String command : commands) {
            String normalizedCommand = normalizeCommand(command);
            if (normalizedCommand.isBlank()) {
                continue;
            }

            getLogger().info("Running startup command: /" + normalizedCommand);
            Bukkit.dispatchCommand(console, normalizedCommand);
        }
    }

    private String normalizeCommand(String command) {
        String trimmedCommand = command == null ? "" : command.trim();
        while (trimmedCommand.startsWith("/")) {
            trimmedCommand = trimmedCommand.substring(1).trim();
        }
        return trimmedCommand;
    }
}
