package me.davidetw.controlx.spigot.listener;

import me.davidetw.controlx.common.bukkit.config.BukkitConfig;
import me.davidetw.controlx.common.bukkit.listener.BukkitControlXListener;
import me.davidetw.controlx.common.bukkit.permission.ControlXBukkitPermission;
import me.davidetw.controlx.common.bukkit.plugin.BukkitControlXPlugin;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.control.model.CurrentControl;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.Optional;

public final class PlayerChatListener extends BukkitControlXListener {

    private final ControlManager controlManager;

    public PlayerChatListener(BukkitControlXPlugin plugin) {
        super(plugin.getJavaPlugin(), BukkitConfig.ENABLE_CHAT);

        this.controlManager = plugin.getControlManager();
    }

    @EventHandler
    public void onEntityDamage(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        String playerName = player.getName();

        Optional<CurrentControl> controlFromPlayer = controlManager.getControlFromPlayer(playerName);
        Optional<CurrentControl> controlFromStaffer = controlManager.getControlFromStaffer(playerName);

        if (controlFromPlayer.isEmpty() && controlFromStaffer.isEmpty()) return;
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
        String eventPlayerName = event.getPlayer().getName();
        String prefix = eventPlayerName.equals(player.getName()) ?
                BukkitConfig.CHAT_PREFIX_HACKER.getValue() : BukkitConfig.CHAT_PREFIX_STAFFER.getValue();

        String message = BukkitConfig.CHAT_FORMAT.getValue()
                .replace("%message%", event.getMessage())
                .replace("%name%", event.getPlayer().getName())
                .replace("%type%", prefix);

        if (BukkitConfig.ENABLE_UNIQUE_CHAT.getValue()) {
            player.sendMessage(message);
            staffer.sendMessage(message);

            Bukkit.getOnlinePlayers().stream()
                    .filter(online -> online.hasPermission(ControlXBukkitPermission.UNIQUE_CHAT_BYPASS.getPermission()))
                    .filter(online -> !online.getName().equals(player.getName()))
                    .filter(online -> !online.getName().equals(staffer.getName()))
                    .forEach(online -> online.sendMessage(message));
        } else {
            Bukkit.broadcastMessage(message);
        }

        if (!BukkitConfig.ENABLE_UNIQUE_CHAT.getValue() || !BukkitConfig.CHAT_CONSOLE_LOG.getValue()) return;

        Bukkit.getConsoleSender().sendMessage(message);
    }

}
