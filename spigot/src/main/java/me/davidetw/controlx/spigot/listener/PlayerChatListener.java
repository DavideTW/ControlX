package me.davidetw.controlx.spigot.listener;

import me.clip.placeholderapi.PlaceholderAPI;
import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.spigot.ControlXSpigotPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.Optional;

public final class PlayerChatListener extends BukkitControlXListener {

    private final ControlXSpigotPlugin plugin;
    private final ControlManager controlManager;

    public PlayerChatListener(ControlXSpigotPlugin plugin) {
        super(plugin.getJavaPlugin(), BukkitConfig.ENABLE_CHAT);

        this.plugin = plugin;
        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onEntityDamage(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        String playerName = player.getName();

        Optional<CurrentControl> controlFromPlayer = controlManager.getControlFromPlayer(playerName);
        Optional<CurrentControl> controlFromStaffer = controlManager.getControlFromStaffer(playerName);

        if (!controlFromPlayer.isPresent() && !controlFromStaffer.isPresent()) return;
        event.setCancelled(true);

        String stafferName;
        String hackerName;

        if (controlFromPlayer.isPresent()) {
            hackerName = playerName;
            stafferName = controlFromPlayer.get().getStafferInfo().getPlayerName();
        } else {
            hackerName = controlFromStaffer.get().getPlayerInfo().getPlayerName();
            stafferName = playerName;
        }

        Player staffer = Bukkit.getPlayer(stafferName);
        Player hacker = Bukkit.getPlayer(hackerName);

        if (staffer == null || !staffer.isOnline()) return;
        if (hacker == null || !hacker.isOnline()) return;

        handleChatEvent(event, hacker, staffer);
    }

    private void handleChatEvent(AsyncPlayerChatEvent event, Player player, Player staffer) {
        Player eventPlayer = event.getPlayer();
        String eventPlayerName = eventPlayer.getName();
        String prefix = eventPlayerName.equals(player.getName()) ?
                BukkitConfig.CHAT_PREFIX_HACKER.getValue() : BukkitConfig.CHAT_PREFIX_STAFFER.getValue();

        String message = BukkitConfig.CHAT_FORMAT.getValue()
                .replace("%message%", event.getMessage())
                .replace("%name%", eventPlayer.getName())
                .replace("%type%", prefix);

        if (plugin.isPlaceholderEnabled()) {
            message = PlaceholderAPI.setPlaceholders(eventPlayer, message);
        }

        if (BukkitConfig.ENABLE_UNIQUE_CHAT.getValue()) {
            player.sendMessage(message);
            staffer.sendMessage(message);

            String finalMessage = message;
            Bukkit.getOnlinePlayers().stream()
                    .filter(online -> online.hasPermission(ControlXBukkitPermission.UNIQUE_CHAT_BYPASS.getPermission()))
                    .filter(online -> !online.getName().equals(player.getName()))
                    .filter(online -> !online.getName().equals(staffer.getName()))
                    .forEach(online -> online.sendMessage(finalMessage));
        } else {
            Bukkit.broadcastMessage(message);
        }

        if (!BukkitConfig.ENABLE_UNIQUE_CHAT.getValue() || !BukkitConfig.CHAT_CONSOLE_LOG.getValue()) return;

        Bukkit.getConsoleSender().sendMessage(message);
    }

}
