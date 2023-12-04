package me.davidetw.controlx.spigot.hooks;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.davidetw.controlx.common.control.ControlManager;
import me.davidetw.controlx.common.control.model.CurrentControl;
import me.davidetw.controlx.common.formatter.ControlXDateFormatter;
import me.davidetw.controlx.spigot.ControlXSpigotPlugin;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public final class ControlXPlaceholder extends PlaceholderExpansion {

    private final ControlManager controlManager;

    public ControlXPlaceholder(ControlXSpigotPlugin plugin) {
        this.controlManager = plugin.getControlManager();
    }

    @Override
    public @Nullable String onPlaceholderRequest(Player player, @NotNull String params) {
        String playerName = player.getName();

        Optional<CurrentControl> optionalControl = controlManager.getControlFromStaffer(playerName);
        if (!optionalControl.isPresent()) optionalControl = controlManager.getControlFromPlayer(playerName);

        if (!optionalControl.isPresent()) return "";

        CurrentControl control = optionalControl.get();

        switch (params) {
            case "staffer":
                return control.getStafferInfo().getPlayerName();
            case "hacker":
                return control.getPlayerInfo().getPlayerName();
            case "duration":
                return ControlXDateFormatter.getDiffDate(control.getStartDate());
            default:
                return "Placeholder not found!";
        }
    }

    @Override
    public @NotNull String getIdentifier() {
        return "controlx";
    }

    @Override
    public @NotNull String getAuthor() {
        return "DavideTW";
    }

    @Override
    public @NotNull String getVersion() {
        return "1.0";
    }

}
